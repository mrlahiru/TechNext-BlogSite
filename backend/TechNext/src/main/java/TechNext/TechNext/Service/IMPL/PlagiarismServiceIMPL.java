package TechNext.TechNext.Service.IMPL;

import TechNext.TechNext.Entity.Artical;
import TechNext.TechNext.Entity.Plagiarism;
import TechNext.TechNext.Repo.ArticalRepo;
import TechNext.TechNext.Repo.PlagiarismRepo;
import TechNext.TechNext.Service.PlagiarismService;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class PlagiarismServiceIMPL implements PlagiarismService {

    @Value("${copyleaks.api.email:}")
    private String copyleaksEmail;

    @Value("${copyleaks.api.key:}")
    private String copyleaksApiKey;

    @Value("${openai.api.key:}")
    private String openaiApiKey;

    @Value("${app.base.url:http://localhost:8080}")
    private String baseUrl;

    private final PlagiarismRepo plagiarismRepository;
    private final ArticalRepo articalRepository;
    private final WebClient copyleaksWebClient;
    private final WebClient openaiWebClient;

    // Cached token and expiry time in milliseconds
    private String cachedToken = null;
    private long tokenExpiryTime = 0;

    public PlagiarismServiceIMPL(PlagiarismRepo plagiarismRepo, ArticalRepo articalRepo, WebClient.Builder webClientBuilder) {
        this.plagiarismRepository = plagiarismRepo;
        this.articalRepository = articalRepo;
        this.copyleaksWebClient = webClientBuilder.baseUrl("https://api.copyleaks.com").build();
        this.openaiWebClient = webClientBuilder.baseUrl("https://api.openai.com").build();
    }

    @Override
    public CompletableFuture<String> checkPlagiarismAsync(Artical artical, String category, String content) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                String scanId = submitToCopyleaks(artical, category, content);
                if (scanId != null) {
                    // Save initial result with pending status
                    savePlagiarismResult(artical, category, content, scanId, "PENDING", 0.0, "COPYLEAKS");
                    return scanId;
                }
                return null;
            } catch (Exception e) {
                log.error("Error in async plagiarism check", e);
                savePlagiarismResult(artical, category, content, null, "FAILED", 0.0, "COPYLEAKS");
                return null;
            }
        });
    }

    @Override
    public double checkPlagiarism(Artical artical, String category, String content) {
        try {
            // First check with ChatGPT for AI-generated content
            double aiScore = checkWithChatGPT(content);

            // Save ChatGPT result
            if (isConfigured("CHATGPT")) {
                savePlagiarismResult(artical, category, content, null, "COMPLETED", aiScore, "CHATGPT");
            }

            // Then submit to Copyleaks for web plagiarism (if configured)
            if (isConfigured("COPYLEAKS")) {
                String scanId = submitToCopyleaks(artical, category, content);

                if (scanId != null) {
                    // Save Copyleaks result with pending status
                    savePlagiarismResult(artical, category, content, scanId, "PENDING", 0.0, "COPYLEAKS");
                }
            }

            return aiScore;
        } catch (Exception e) {
            log.error("Error checking plagiarism for article {} category {}", artical.getArticalId(), category, e);
            savePlagiarismResult(artical, category, content, null, "FAILED", 0.0, "COMBINED");
            return 0.0;
        }
    }

    private boolean isConfigured(String service) {
        switch (service) {
            case "CHATGPT":
                return openaiApiKey != null && !openaiApiKey.trim().isEmpty();
            case "COPYLEAKS":
                return copyleaksEmail != null && !copyleaksEmail.trim().isEmpty() &&
                        copyleaksApiKey != null && !copyleaksApiKey.trim().isEmpty();
            default:
                return false;
        }
    }

    private double checkWithChatGPT(String content) {
        if (!isConfigured("CHATGPT")) {
            log.warn("OpenAI API key not configured, skipping AI detection");
            return 0.0;
        }

        try {
            String prompt = "Analyze the following text and determine if it appears to be AI-generated. " +
                    "Respond with only a number between 0-100 representing the percentage likelihood " +
                    "that this text was generated by AI:\n\n" + content;

            Map<String, Object> requestBody = Map.of(
                    "model", "gpt-3.5-turbo",
                    "messages", new Object[]{
                            Map.of("role", "user", "content", prompt)
                    },
                    "max_tokens", 10,
                    "temperature", 0.1
            );

            JsonNode response = openaiWebClient.post()
                    .uri("/v1/chat/completions")
                    .header("Authorization", "Bearer " + openaiApiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            if (response != null && response.has("choices") && response.get("choices").size() > 0) {
                String aiResponse = response.get("choices").get(0).get("message").get("content").asText().trim();
                try {
                    return Double.parseDouble(aiResponse.replaceAll("[^0-9.]", ""));
                } catch (NumberFormatException e) {
                    log.warn("Could not parse AI detection score: {}", aiResponse);
                    return 0.0;
                }
            }
        } catch (WebClientResponseException e) {
            if (e.getStatusCode().value() == 429) {
                log.warn("OpenAI API rate limit exceeded, returning default score");
                return 5.0; // Return a low default score for rate limiting
            }
            log.error("Error checking with ChatGPT: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Error checking with ChatGPT", e);
        }
        return 0.0;
    }
    private String submitToCopyleaks(Artical artical, String category, String content) {
        if (!isConfigured("COPYLEAKS")) {
            log.warn("Copyleaks credentials not configured, skipping web plagiarism check");
            return null;
        }

        try {
            String token = getToken();
            if (token == null) {
                log.error("Failed to obtain Copyleaks access token");
                return null;
            }

            String scanId = UUID.randomUUID().toString();
            String filename = category + "_" + artical.getArticalId() + ".txt";

            // Convert content to base64
            String base64Content = Base64.getEncoder().encodeToString(content.getBytes(StandardCharsets.UTF_8));

            // Include required 'webhooks.status' inside properties to fix 400 error
            Map<String, Object> requestBody = Map.of(
                    "base64", base64Content,
                    "filename", filename,
                    "properties", Map.of(
                            "sandbox", true,
                            "webhooks", Map.of(
                                    "status", ""  // Use empty string or webhook URL here
                            )
                    )
            );

            var response = copyleaksWebClient.put()
                    .uri("/v3/scans/submit/file/{scanId}", scanId)
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .toEntity(Void.class)
                    .block();

            if (response != null && response.getStatusCode().is2xxSuccessful()) {
                log.info("Scan submitted successfully with scanId: {}", scanId);
                return scanId;
            } else {
                log.error("Failed to submit scan. Status: {}", response != null ? response.getStatusCode() : "null");
                return null;
            }

        } catch (WebClientResponseException e) {
            log.error("Copyleaks API error: {} - {}", e.getStatusCode(), e.getResponseBodyAsString());
            return null;
        } catch (Exception e) {
            log.error("Error submitting plagiarism scan", e);
            return null;
        }
    }

    private synchronized String getToken() {
        long now = System.currentTimeMillis();

        // Return cached token if still valid (with 1 hour buffer)
        if (cachedToken != null && now < (tokenExpiryTime - 3600000)) {
            return cachedToken;
        }

        try {
            Map<String, String> authRequest = Map.of(
                    "email", copyleaksEmail,
                    "key", copyleaksApiKey
            );

            JsonNode authResponse = WebClient.create("https://id.copyleaks.com")
                    .post()
                    .uri("/v3/account/login/api")
                    .header("Content-Type", "application/json")
                    .bodyValue(authRequest)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            if (authResponse != null && authResponse.has("access_token")) {
                cachedToken = authResponse.get("access_token").asText();
                tokenExpiryTime = now + 48L * 60 * 60 * 1000; // 48 hours
                log.info("Obtained new Copyleaks access token, expires at: {}",
                        LocalDateTime.now().plusHours(48));
                return cachedToken;
            } else {
                log.error("Failed to obtain access token: {}", authResponse);
            }

        } catch (WebClientResponseException e) {
            log.error("Authentication failed with status {}: {}", e.getStatusCode(), e.getResponseBodyAsString());
        } catch (Exception e) {
            log.error("Authentication with Copyleaks API failed", e);
        }

        // Clear cached token on failure
        cachedToken = null;
        tokenExpiryTime = 0;
        return null;
    }

    private void savePlagiarismResult(Artical artical, String category, String content,
                                      String scanId, String status, double score, String source) {
        try {
            Plagiarism plagiarism = new Plagiarism();
            plagiarism.setArtical(artical);
            plagiarism.setCategory(category);
            plagiarism.setContent(content);
            plagiarism.setScanId(scanId);
            plagiarism.setStatus(status);
            plagiarism.setPlagiarismPercentage(score);
            plagiarism.setSource(source);
            plagiarism.setCheckedDate(LocalDateTime.now());

            plagiarismRepository.save(plagiarism);
            log.info("Saved plagiarism result for article {} category {} with status {} and source {}",
                    artical.getArticalId(), category, status, source);
        } catch (Exception e) {
            log.error("Error saving plagiarism result", e);
        }
    }

    public void updatePlagiarismResult(String scanId, String status, double score, String details) {
        try {
            Optional<Plagiarism> plagiarismOpt = plagiarismRepository.findByScanId(scanId);
            if (plagiarismOpt.isPresent()) {
                Plagiarism plagiarism = plagiarismOpt.get();
                plagiarism.setStatus(status);
                plagiarism.setPlagiarismPercentage(Math.max(plagiarism.getPlagiarismPercentage(), score));
                plagiarism.setDetails(details);
                plagiarismRepository.save(plagiarism);
                log.info("Updated plagiarism result for scanId {} with status {} and score {}",
                        scanId, status, score);
            } else {
                log.warn("No plagiarism result found for scanId: {}", scanId);
            }
        } catch (Exception e) {
            log.error("Error updating plagiarism result for scanId: {}", scanId, e);
        }
    }
}

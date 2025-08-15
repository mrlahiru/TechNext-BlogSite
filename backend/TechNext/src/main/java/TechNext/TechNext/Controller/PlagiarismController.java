package TechNext.TechNext.Controller;

import TechNext.TechNext.Entity.Artical;
import TechNext.TechNext.Entity.Plagiarism;
import TechNext.TechNext.Repo.ArticalRepo;
import TechNext.TechNext.Repo.PlagiarismRepo;
import TechNext.TechNext.Service.PlagiarismService;
import TechNext.TechNext.Service.IMPL.PlagiarismServiceIMPL;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("api/v1/plagiarism")
@CrossOrigin(origins = "*")
@Slf4j
public class PlagiarismController {

    @Autowired
    private ArticalRepo articalRepository;

    @Autowired
    private PlagiarismRepo plagiarismRepository;

    @Autowired
    private PlagiarismService plagiarismCheckService;

    @Autowired
    private PlagiarismServiceIMPL plagiarismServiceImpl;

    @PostMapping("/check/{id}")
    public ResponseEntity<?> checkArticlePlagiarism(@PathVariable int id) {
        try {
            Optional<Artical> articalOpt = articalRepository.findById(id);
            if (articalOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Article not found", "articleId", id));
            }

            Artical artical = articalOpt.get();
            Map<String, Object> results = new HashMap<>();

            // Check each field asynchronously
            CompletableFuture<Double> titleFuture = CompletableFuture.supplyAsync(() ->
                    plagiarismCheckService.checkPlagiarism(artical, "Title", artical.getTitle()));

            CompletableFuture<Double> descFuture = CompletableFuture.supplyAsync(() ->
                    plagiarismCheckService.checkPlagiarism(artical, "Description", artical.getDescription()));

            CompletableFuture<Double> p1Future = CompletableFuture.supplyAsync(() ->
                    plagiarismCheckService.checkPlagiarism(artical, "Paragraph1", artical.getParagraph1()));

            CompletableFuture<Double> p2Future = CompletableFuture.supplyAsync(() ->
                    plagiarismCheckService.checkPlagiarism(artical, "Paragraph2", artical.getParagraph2()));

            CompletableFuture<Double> p3Future = CompletableFuture.supplyAsync(() ->
                    plagiarismCheckService.checkPlagiarism(artical, "Paragraph3", artical.getParagraph3()));

            // Wait for all checks to complete
            CompletableFuture.allOf(titleFuture, descFuture, p1Future, p2Future, p3Future).join();

            results.put("articleId", id);
            results.put("title", Map.of("score", titleFuture.get(), "status", "completed"));
            results.put("description", Map.of("score", descFuture.get(), "status", "completed"));
            results.put("paragraph1", Map.of("score", p1Future.get(), "status", "completed"));
            results.put("paragraph2", Map.of("score", p2Future.get(), "status", "completed"));
            results.put("paragraph3", Map.of("score", p3Future.get(), "status", "completed"));

            // Calculate overall score
            double overallScore = (titleFuture.get() + descFuture.get() + p1Future.get() +
                    p2Future.get() + p3Future.get()) / 5.0;
            results.put("overallScore", Math.round(overallScore * 100.0) / 100.0);
            results.put("message", "Plagiarism check completed. Detailed results will be updated via webhook if Copyleaks is configured.");

            return ResponseEntity.ok(results);

        } catch (Exception e) {
            log.error("Error checking plagiarism for article {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Internal server error", "message", e.getMessage()));
        }
    }

    @GetMapping("/results/{articleId}")
    public ResponseEntity<?> getPlagiarismResults(@PathVariable int articleId) {
        try {
            List<Plagiarism> results = plagiarismRepository.findByArticleId(articleId);

            Map<String, Object> response = new HashMap<>();
            response.put("articleId", articleId);
            response.put("results", results);
            response.put("totalChecks", results.size());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error retrieving plagiarism results for article {}", articleId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Internal server error", "message", e.getMessage()));
        }
    }

    @PostMapping("/webhook/status/{scanId}")
    public ResponseEntity<String> handleScanStatus(@PathVariable String scanId,
                                                   @RequestBody Map<String, Object> payload) {
        try {
            log.info("Received scan status webhook for scanId {}: {}", scanId, payload);

            String status = (String) payload.get("status");
            if ("Completed".equalsIgnoreCase(status)) {
                // Get the scan results
                handleScanCompleted(scanId, payload);
            } else if ("Failed".equalsIgnoreCase(status) || "Error".equalsIgnoreCase(status)) {
                plagiarismServiceImpl.updatePlagiarismResult(scanId, "FAILED", 0.0,
                        "Scan failed: " + payload.get("message"));
            }

            return ResponseEntity.ok("Webhook processed successfully");
        } catch (Exception e) {
            log.error("Error processing webhook for scanId {}", scanId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing webhook");
        }
    }

    @PostMapping("/webhook/completed/{scanId}")
    public ResponseEntity<String> handleScanCompleted(@PathVariable String scanId,
                                                      @RequestBody Map<String, Object> payload) {
        try {
            log.info("Received scan completed webhook for scanId {}: {}", scanId, payload);

            // Extract plagiarism score from payload
            double score = 0.0;
            String details = "Scan completed";

            if (payload.containsKey("results")) {
                Map<String, Object> results = (Map<String, Object>) payload.get("results");
                if (results.containsKey("score")) {
                    Object scoreObj = results.get("score");
                    if (scoreObj instanceof Number) {
                        score = ((Number) scoreObj).doubleValue();
                    }
                }
                details = results.toString();
            }

            plagiarismServiceImpl.updatePlagiarismResult(scanId, "COMPLETED", score, details);

            return ResponseEntity.ok("Scan completed webhook processed");
        } catch (Exception e) {
            log.error("Error processing completed webhook for scanId {}", scanId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing completed webhook");
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        try {
            Map<String, Object> health = new HashMap<>();
            health.put("status", "UP");
            health.put("service", "Plagiarism Checker");
            health.put("timestamp", java.time.LocalDateTime.now().toString());

            // Add some statistics
            long totalResults = plagiarismRepository.count();
            long pendingResults = plagiarismRepository.countByStatus("PENDING");
            long completedResults = plagiarismRepository.countByStatus("COMPLETED");
            Double avgScore = plagiarismRepository.getAverageScore();

            health.put("statistics", Map.of(
                    "totalResults", totalResults,
                    "pendingResults", pendingResults,
                    "completedResults", completedResults,
                    "averageScore", avgScore != null ? Math.round(avgScore * 100.0) / 100.0 : 0.0
            ));

            return ResponseEntity.ok(health);
        } catch (Exception e) {
            log.error("Health check failed", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", "DOWN", "error", e.getMessage()));
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        try {
            Map<String, Object> stats = new HashMap<>();

            long totalArticles = articalRepository.count();
            long totalResults = plagiarismRepository.count();
            long pendingResults = plagiarismRepository.countByStatus("PENDING");
            long completedResults = plagiarismRepository.countByStatus("COMPLETED");
            long failedResults = plagiarismRepository.countByStatus("FAILED");
            Double avgScore = plagiarismRepository.getAverageScore();

            stats.put("totalArticles", totalArticles);
            stats.put("totalResults", totalResults);
            stats.put("pendingResults", pendingResults);
            stats.put("completedResults", completedResults);
            stats.put("failedResults", failedResults);
            stats.put("averageScore", avgScore != null ? Math.round(avgScore * 100.0) / 100.0 : 0.0);

            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            log.error("Error getting statistics", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Failed to get statistics"));
        }
    }
}
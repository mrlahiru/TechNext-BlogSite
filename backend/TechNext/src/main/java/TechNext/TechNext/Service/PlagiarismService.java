package TechNext.TechNext.Service;

import TechNext.TechNext.Entity.Artical;
import java.util.concurrent.CompletableFuture;

public interface PlagiarismService {

    /**
     * Check plagiarism synchronously and return immediate AI detection score
     * @param artical The article entity
     * @param category The category/field being checked
     * @param content The text content to check
     * @return Plagiarism score (0-100)
     */
    double checkPlagiarism(Artical artical, String category, String content);

    /**
     * Check plagiarism asynchronously
     * @param artical The article entity
     * @param category The category/field being checked
     * @param content The text content to check
     * @return CompletableFuture with scan ID
     */
    CompletableFuture<String> checkPlagiarismAsync(Artical artical, String category, String content);
}
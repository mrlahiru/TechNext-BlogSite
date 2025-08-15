package TechNext.TechNext.Repo;

import TechNext.TechNext.Entity.Plagiarism;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlagiarismRepo extends JpaRepository<Plagiarism, Long> {

    /**
     * Find plagiarism result by scan ID
     */
    Optional<Plagiarism> findByScanId(String scanId);

    /**
     * Find all plagiarism results for a specific article
     */
    @Query("SELECT p FROM Plagiarism p WHERE p.artical.articalId = :articleId ORDER BY p.checkedDate DESC")
    List<Plagiarism> findByArticleId(@Param("articleId") Integer articleId);

    /**
     * Find plagiarism results by article ID and category
     */
    @Query("SELECT p FROM Plagiarism p WHERE p.artical.articalId = :articleId AND p.category = :category ORDER BY p.checkedDate DESC")
    List<Plagiarism> findByArticleIdAndCategory(@Param("articleId") Integer articleId, @Param("category") String category);

    /**
     * Find plagiarism results by status
     */
    List<Plagiarism> findByStatusOrderByCheckedDateAsc(String status);

    /**
     * Find pending plagiarism results
     */
    @Query("SELECT p FROM Plagiarism p WHERE p.status = 'PENDING' ORDER BY p.checkedDate ASC")
    List<Plagiarism> findPendingResults();

    /**
     * Get latest result for article and category
     */
    @Query("SELECT p FROM Plagiarism p WHERE p.artical.articalId = :articleId AND p.category = :category ORDER BY p.checkedDate DESC LIMIT 1")
    Optional<Plagiarism> findLatestByArticleIdAndCategory(@Param("articleId") Integer articleId, @Param("category") String category);

    /**
     * Count results by status
     */
    long countByStatus(String status);

    /**
     * Get average score for completed results
     */
    @Query("SELECT AVG(p.plagiarismPercentage) FROM Plagiarism p WHERE p.status = 'COMPLETED' AND p.plagiarismPercentage > 0")
    Double getAverageScore();

    /**
     * Find all results for an article with details
     */
    @Query("SELECT p FROM Plagiarism p JOIN FETCH p.artical WHERE p.artical.articalId = :articleId")
    List<Plagiarism> findByArticleIdWithDetails(@Param("articleId") Integer articleId);
}
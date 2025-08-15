//package TechNext.TechNext.Entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import lombok.AllArgsConstructor;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "plagiarism_results")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class PlagiarismResult {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(name = "article_id", nullable = false)
//    private Integer articleId;
//
//    @Column(name = "category", nullable = false)
//    private String category;
//
//    @Column(name = "content", columnDefinition = "TEXT")
//    private String content;
//
//    @Column(name = "scan_id")
//    private String scanId;
//
//    @Column(name = "status", nullable = false)
//    private String status; // PENDING, COMPLETED, FAILED
//
//    @Column(name = "score")
//    private Double score;
//
//    @Column(name = "details", columnDefinition = "TEXT")
//    private String details;
//
//    @Column(name = "created_at", nullable = false)
//    private LocalDateTime createdAt;
//
//    @Column(name = "updated_at", nullable = false)
//    private LocalDateTime updatedAt;
//
//    @PrePersist
//    protected void onCreate() {
//        createdAt = LocalDateTime.now();
//        updatedAt = LocalDateTime.now();
//    }
//
//    @PreUpdate
//    protected void onUpdate() {
//        updatedAt = LocalDateTime.now();
//    }
//}
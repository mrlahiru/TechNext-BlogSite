package TechNext.TechNext.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "plagiarism")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plagiarism {

    @Id
    @Column(name = "plagiarism_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long plagiarismId;

    // Relationship with Article
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artical_id", nullable = false)
    private Artical artical;

    @Column(name = "plagiarism_percentage")
    private Double plagiarismPercentage = 0.0;

    @Column(name = "plagiarism_category", length = 50)
    private String category; // e.g., "Title", "Description", "Paragraph1"

    @Column(name = "checked_date")
    private LocalDateTime checkedDate;

    @Column(name = "scan_id", length = 100)
    private String scanId;

    @Column(name = "status", length = 20)
    private String status = "PENDING"; // PENDING, COMPLETED, FAILED

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "details", columnDefinition = "TEXT")
    private String details;

    @Column(name = "source", length = 50)
    private String source; // CHATGPT, COPYLEAKS, COMBINED

    @PrePersist
    protected void onCreate() {
        if (checkedDate == null) {
            checkedDate = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        // Update timestamp could be added here if needed
    }
}
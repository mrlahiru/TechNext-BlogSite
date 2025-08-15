package TechNext.TechNext.Entity;

import TechNext.TechNext.Entity.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "artical")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Artical {

    @Id
    @Column(name = "artical_id", length = 45)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int articalId;

    @Column(name = "title", length = 100, nullable = false)
    private String title;

    @Column(name = "description", length = 250, nullable = false)
    private String description;

    @Lob
    @Column(name = "paragraph1", columnDefinition = "TEXT", nullable = false)
    private String paragraph1;

    @Lob
    @Column(name = "paragraph2", columnDefinition = "TEXT", nullable = false)
    private String paragraph2;

    @Lob
    @Column(name = "paragraph3", columnDefinition = "TEXT", nullable = false)
    private String paragraph3;

    @Lob
    @Column(name = "artical_image", columnDefinition = "LONGBLOB", nullable = true)
    private byte[] articalImage;

    @Lob
    @Column(name = "artical_image2", columnDefinition = "LONGBLOB", nullable = true)
    private byte[] articalImage2;

    @Lob
    @Column(name = "artical_image3", columnDefinition = "LONGBLOB", nullable = true)
    private byte[] articalImage3;

    @Column(name = "active_state", columnDefinition = "TINYINT")
    private boolean activeState;

    @CreationTimestamp
    @Column(name = "created_date", nullable = false, updatable = false)
    private Date createdDate;

    @Column(name = "writer_id", length = 45)
    private int writerId;

    @OneToMany(mappedBy = "artical", cascade = CascadeType.ALL)
    private List<Plagiarism> results;

}

package TechNext.TechNext.Entity;

import TechNext.TechNext.Entity.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@Table(name = "reader")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Reader {

    @Id
    @Column(name = "reader_id", length = 45)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int readerId;

    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @Column(name = "email", length = 100, nullable = false)
    private String email;

    @Column(name = "password", length = 100, nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", length = 100, nullable = false)
    private UserType userType;

    @Lob
    @Column(name = "profile_image", columnDefinition = "LONGBLOB", nullable = true)
    private byte[] profileImage;

    @Column(name = "active_state", columnDefinition = "TINYINT")
    private boolean activeState;

    @CreationTimestamp
    @Column(name = "created_date", nullable = false, updatable = false)
    private Date createdDate;
}

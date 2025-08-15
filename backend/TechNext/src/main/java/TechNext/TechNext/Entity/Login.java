package TechNext.TechNext.Entity;

import TechNext.TechNext.Entity.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "login")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Login {

    @Id
    @Column(name = "login_id", length = 45)
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int loginId;

    @Column(name = "user_id", length = 45, nullable = false)
    private int userId;

    @Column(name = "email", length = 100, nullable = false)
    private String email;

    @Column(name = "password", length = 100, nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", length = 100, nullable = false)
    private UserType userType;

    @Column(name = "full_name", length = 100, nullable = false)
    private String fullName;

    @Column(name = "active_state", columnDefinition = "TINYINT")
    private boolean activeState;

    @Lob
    @Column(name = "profile_image", columnDefinition = "LONGBLOB")
    private byte[] profileImage;
}

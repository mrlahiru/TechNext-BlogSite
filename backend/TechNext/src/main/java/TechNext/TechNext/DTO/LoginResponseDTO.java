package TechNext.TechNext.DTO;


import TechNext.TechNext.Entity.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginResponseDTO {



    private int userId;

    private String email;

    private UserType userType;

    private String fullName;


    private boolean activeState;


    private String profileImage;
}

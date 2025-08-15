package TechNext.TechNext.DTO;

import TechNext.TechNext.Entity.enums.UserType;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ReaderDTO {

    private String fullName;
    private String email;
    private String password;
    private UserType userType ;
    private MultipartFile profileImage; // for uploading profile picture
    private boolean activeState = true;
    private String profileImageBase64; // ✅ for frontend display

}

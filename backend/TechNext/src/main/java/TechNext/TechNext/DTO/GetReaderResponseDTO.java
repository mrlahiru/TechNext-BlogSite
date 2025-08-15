package TechNext.TechNext.DTO;

import TechNext.TechNext.Entity.enums.UserType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GetReaderResponseDTO {

    private String fullName;
    private String email;
    private String password;
    private UserType userType ;
    private boolean activeState = true;
    private String profileImageBase64; // ✅ for frontend display
}

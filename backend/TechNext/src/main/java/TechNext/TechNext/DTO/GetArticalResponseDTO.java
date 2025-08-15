package TechNext.TechNext.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GetArticalResponseDTO {

    private int articalId;

    private String title;
    private String description;
    private String paragraph1;
    private String paragraph2;
    private String paragraph3;
    private boolean activeState;
    private Date createdDate;
    private int writerId;

    private String articalImageBase64;
    private String articalImage2Base64;
    private String articalImage3Base64;
}

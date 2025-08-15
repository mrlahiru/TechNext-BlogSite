package TechNext.TechNext.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ArticalDTO {


    private String title;
    private String description;
    private String paragraph1;
    private String paragraph2;
    private String paragraph3;

    private MultipartFile articalImage;
    private MultipartFile articalImage2;
    private MultipartFile articalImage3;
    private boolean activeState;
    private Date createdDate;
    private int writerId;

    private String articalImageBase64;
    private String articalImage2Base64;
    private String articalImage3Base64;


}

package TechNext.TechNext.Controller;

import TechNext.TechNext.DTO.*;
import TechNext.TechNext.Service.ArticalService;
import TechNext.TechNext.Utill.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/artical")
@CrossOrigin
public class ArticalController {

    @Autowired
    private ArticalService articalService;

    @PostMapping(value = "/save", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<StandardResponse> saveArtical (@ModelAttribute ArticalDTO articalDTO) {

        String message = articalService.saveArtical(articalDTO);

        return new ResponseEntity<>(
                new StandardResponse(201, "Success", message),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/allArticals")
    public ResponseEntity<StandardResponse> getAllArticals () {

        List<GetArticalResponseDTO> articals = articalService.getAllArticals();

        return new ResponseEntity<>(
                new StandardResponse(200, "Success", articals),
                HttpStatus.OK
        );
    }

    @GetMapping("/seeMoreDetails/{articalId}")
    public ResponseEntity<StandardResponse> seeMoreDetails(@PathVariable int articalId) {
        List<GetArticalResponseDTO> artical = articalService.seeMoreDetails(articalId);

        if (artical != null) {
            return new ResponseEntity<>(
                    new StandardResponse(200, "Success", artical),
                    HttpStatus.OK
            );
        } else {
            return new ResponseEntity<>(
                    new StandardResponse(404, "Reader not found", null),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    @PutMapping("/activate_artical/{articalId}")
    public ResponseEntity<StandardResponse> activateArtical(@PathVariable int articalId) {
        String message = articalService.activateArtical(articalId);

        return new ResponseEntity<>(
                new StandardResponse(200, "Success", message),
                HttpStatus.OK
        );
    }
}

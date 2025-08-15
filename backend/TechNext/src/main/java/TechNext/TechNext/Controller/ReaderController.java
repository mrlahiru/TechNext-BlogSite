package TechNext.TechNext.Controller;

import TechNext.TechNext.DTO.GetArticalResponseDTO;
import TechNext.TechNext.DTO.GetReaderResponseDTO;
import TechNext.TechNext.DTO.LoginDTO;
import TechNext.TechNext.DTO.ReaderDTO;
import TechNext.TechNext.Entity.Login;
import TechNext.TechNext.Service.ReaderService;
import TechNext.TechNext.Utill.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/reader")
@CrossOrigin
public class ReaderController {

    @Autowired
    private ReaderService readerService;

    @PostMapping(value = "/save", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<StandardResponse> registerReader (@ModelAttribute ReaderDTO readerDTO) {

        String message = readerService.registerReader(readerDTO);

        return new ResponseEntity<>(
                new StandardResponse(201, "Success", message),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/login")
    public ResponseEntity<StandardResponse> loginReader(@RequestBody LoginDTO loginDTO) {
        Login login = readerService.loginReader(loginDTO.getEmail(), loginDTO.getPassword());

        if (login != null) {
            // Prepare the response body
            Map<String, Object> responseBody = new HashMap<>();
            responseBody.put("email", login.getEmail());
            responseBody.put("userType", login.getUserType().toString());
            responseBody.put("activeState", login.isActiveState());
            responseBody.put("activeState", login.isActiveState());



            // Convert profile image (byte[]) to Base64 string
            if (login.getProfileImage() != null) {
                String base64Image = "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(login.getProfileImage());
                responseBody.put("profileImage", base64Image); // Add profile image to the response
            }

            return new ResponseEntity<>(new StandardResponse(200, "Login successful", responseBody), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(new StandardResponse(401, "Invalid email or password", null), HttpStatus.UNAUTHORIZED);
        }
    }


@GetMapping("/getReaderDetails/{readerId}")
public ResponseEntity<StandardResponse> getReaderDetails(@PathVariable int readerId) {
    List<GetReaderResponseDTO> Reader = readerService.getReaderDetails(readerId);

    if (Reader != null) {
        return new ResponseEntity<>(
                new StandardResponse(200, "Success", Reader),
                HttpStatus.OK
        );
    } else {
        return new ResponseEntity<>(
                new StandardResponse(404, "Reader not found", null),
                HttpStatus.NOT_FOUND
        );
    }
}}

package TechNext.TechNext.Service;

import TechNext.TechNext.DTO.ArticalDTO;
import TechNext.TechNext.DTO.GetArticalResponseDTO;
import TechNext.TechNext.DTO.LoginResponseDTO;
import TechNext.TechNext.DTO.ReaderDTO;

import java.util.List;

public interface ArticalService {

    String saveArtical(ArticalDTO articalDTO);

    List<GetArticalResponseDTO> getAllArticals();


    List<LoginResponseDTO> getReaderByLoginId(int loginId);

    List<GetArticalResponseDTO> seeMoreDetails(int articalId);

    String activateArtical(int articalId);
}

package TechNext.TechNext.Service;

import TechNext.TechNext.DTO.GetArticalResponseDTO;
import TechNext.TechNext.DTO.GetReaderResponseDTO;
import TechNext.TechNext.DTO.ReaderDTO;
import TechNext.TechNext.Entity.Login;

import java.util.List;

public interface ReaderService {

    String registerReader(ReaderDTO readerDTO);
    Login loginReader(String email, String password);

    List<GetReaderResponseDTO> getReaderDetails(int readerId);
}

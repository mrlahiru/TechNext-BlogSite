package TechNext.TechNext.Service.IMPL;

import TechNext.TechNext.DTO.GetArticalResponseDTO;
import TechNext.TechNext.DTO.GetReaderResponseDTO;
import TechNext.TechNext.DTO.LoginResponseDTO;
import TechNext.TechNext.DTO.ReaderDTO;
import TechNext.TechNext.Entity.Login;
import TechNext.TechNext.Entity.Reader;
import TechNext.TechNext.Entity.enums.UserType;
import TechNext.TechNext.Repo.LoginRepo;
import TechNext.TechNext.Repo.ReaderRepo;
import TechNext.TechNext.Service.ReaderService;
import TechNext.TechNext.Utill.Mappers.ReaderMapper;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ReaderServiceIMPL implements ReaderService {

    @Autowired
    private ReaderMapper readerMapper;

    @Autowired
    private ReaderRepo readerRepo;

    @Autowired
    private LoginRepo loginRepo;



    @Override
    public String registerReader(ReaderDTO readerDTO) {
        Reader reader = readerMapper.dtoToEntity(readerDTO);

        boolean existsById = readerRepo.existsById(reader.getReaderId());
        boolean existsByEmail = readerRepo.existsByEmail(reader.getEmail());

        if (!existsById && !existsByEmail) {
            try {
                // Save profile image if present
                if (readerDTO.getProfileImage() != null && !readerDTO.getProfileImage().isEmpty()) {
                    reader.setProfileImage(readerDTO.getProfileImage().getBytes());
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to read profile image", e);
            }

            String hashedPassword = BCrypt.hashpw(reader.getPassword(), BCrypt.gensalt(10)); // salt rounds = 10
            reader.setPassword(hashedPassword);

            // Save passenger to database
            readerRepo.save(reader);

            // Save to login table
            Login login = new Login();
            login.setUserId(reader.getReaderId());
            login.setEmail(reader.getEmail());
            login.setPassword(hashedPassword); // Save hashed password here too
            login.setUserType(UserType.READER);
            login.setFullName(reader.getFullName());
            login.setActiveState(reader.isActiveState());// Add first name
            login.setProfileImage(reader.getProfileImage()); // Add profile image
            loginRepo.save(login);

            return "Saved successfully";
        } else {
            throw new DuplicateKeyException("Reader with this ID or Email already exists");
        }
    }

    @Override
    public Login loginReader(String email, String password) {
        Login login = loginRepo.findByEmail(email);

        if (login != null && BCrypt.checkpw(password, login.getPassword())) {
            // password matches
            return login;
        }
        return null; // authentication failed
    }

    @Override
    public List<GetReaderResponseDTO> getReaderDetails(int readerId) {
        List<Reader> reader = readerRepo.findAllByReaderId(readerId);
        if(reader.size()>0)
        {
            List<GetReaderResponseDTO> allreaders = readerMapper.entityListToDtoList2(reader);
            //methana ara kalin wage modelmappers use karala nemei Mapstuct use karala tiyenne
            return allreaders;
        }
        else {
            throw new RuntimeException("Not Found");
        }
    }
}

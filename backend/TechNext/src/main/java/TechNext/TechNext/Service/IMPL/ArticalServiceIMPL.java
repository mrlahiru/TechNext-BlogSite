package TechNext.TechNext.Service.IMPL;

import TechNext.TechNext.DTO.*;
import TechNext.TechNext.Entity.Artical;
import TechNext.TechNext.Entity.Login;
import TechNext.TechNext.Entity.Reader;
import TechNext.TechNext.Repo.ArticalRepo;
import TechNext.TechNext.Repo.LoginRepo;
import TechNext.TechNext.Service.ArticalService;
import TechNext.TechNext.Utill.Mappers.ArticalMapper;
import TechNext.TechNext.Utill.Mappers.ReaderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArticalServiceIMPL implements ArticalService {

    @Autowired
    private ArticalMapper articalMapper;

    @Autowired
    private ReaderMapper readerMapper;

    @Autowired
    private ArticalRepo articalRepo;

    @Autowired
    private LoginRepo loginRepo;

    @Override
    public String saveArtical(ArticalDTO articalDTO) {
        Artical artical = articalMapper.DtoToEntity(articalDTO);

        boolean existsById = articalRepo.existsById(artical.getArticalId());

        if (!existsById) {
            try {
                // Save profile image if present
                if (articalDTO.getArticalImage() != null && !articalDTO.getArticalImage().isEmpty()) {
                    artical.setArticalImage(articalDTO.getArticalImage().getBytes());
                }
                if (articalDTO.getArticalImage2() != null && !articalDTO.getArticalImage2().isEmpty()) {
                    artical.setArticalImage2(articalDTO.getArticalImage2().getBytes());
                }
                if (articalDTO.getArticalImage3() != null && !articalDTO.getArticalImage3().isEmpty()) {
                    artical.setArticalImage3(articalDTO.getArticalImage3().getBytes());
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to read profile image", e);
            }

            // Save passenger to database
            articalRepo.save(artical);
            return "Saved successfully";
        } else {
            throw new DuplicateKeyException("Artical with this ID  already exists");
        }
    }

    @Override
    public List<GetArticalResponseDTO> getAllArticals() {
        List<Artical> articalList = articalRepo.findAll();

        return articalList.stream()
                .map(articalMapper::EntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoginResponseDTO> getReaderByLoginId(int loginId) {
        List<Login> logins = loginRepo.findAllByLoginId(loginId);
        if(logins.size()>0)
        {
            List<LoginResponseDTO> allreaders = readerMapper.entityListToDtoList(logins);
            //methana ara kalin wage modelmappers use karala nemei Mapstuct use karala tiyenne
            return allreaders;
        }
        else {
            throw new RuntimeException("Not Found");
        }
    }

    @Override
    public List<GetArticalResponseDTO> seeMoreDetails(int articalId) {
        List<Artical> artical = articalRepo.findAllByArticalId(articalId);
        if(artical.size()>0)
        {
            List<GetArticalResponseDTO> allreaders = articalMapper.entityListToDtoList2(artical);
            //methana ara kalin wage modelmappers use karala nemei Mapstuct use karala tiyenne
            return allreaders;
        }
        else {
            throw new RuntimeException("Not Found");
        }
    }

    @Override
    public String activateArtical(int articalId) {
        Artical artical = articalRepo.findById(articalId)
                .orElseThrow(() -> new RuntimeException("Private Application not found with ID: " + articalId));

        artical.setActiveState(true);
        articalRepo.save(artical);

        return "Artical ID " + articalId + " has been approved.";
    }

}

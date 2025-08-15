package TechNext.TechNext.Utill.Mappers;

import TechNext.TechNext.DTO.*;
import TechNext.TechNext.Entity.Artical;
import TechNext.TechNext.Entity.Login;
import TechNext.TechNext.Entity.Reader;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ArticalMapper {

    @Mapping(source = "articalImage", target = "articalImage", qualifiedByName = "mapImage")
    @Mapping(source = "articalImage2", target = "articalImage2", qualifiedByName = "mapImage")
    @Mapping(source = "articalImage3", target = "articalImage3", qualifiedByName = "mapImage")
    Artical DtoToEntity(ArticalDTO articalDTO);

    // For converting Entity with byte[] -> DTO with base64 strings
    @Mapping(target = "articalImageBase64", source = "articalImage", qualifiedByName = "mapImageToBase64")
    @Mapping(target = "articalImage2Base64", source = "articalImage2", qualifiedByName = "mapImageToBase64")
    @Mapping(target = "articalImage3Base64", source = "articalImage3", qualifiedByName = "mapImageToBase64")
    GetArticalResponseDTO EntityToDto(Artical artical);

    List<GetArticalResponseDTO> entityListToDtoList2(List<Artical> articals);

    @Named("mapImage")
    default byte[] mapImage(MultipartFile file) {
        try {
            return file != null ? file.getBytes() : null;
        } catch (IOException e) {
            throw new RuntimeException("Failed to convert image", e);
        }
    }

    @Named("mapImageToBase64")
    default String mapImageToBase64(byte[] imageBytes) {
        return imageBytes != null ? Base64.getEncoder().encodeToString(imageBytes) : null;
    }

}

package TechNext.TechNext.Utill.Mappers;

import TechNext.TechNext.DTO.GetArticalResponseDTO;
import TechNext.TechNext.DTO.GetReaderResponseDTO;
import TechNext.TechNext.DTO.LoginResponseDTO;
import TechNext.TechNext.DTO.ReaderDTO;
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
public interface ReaderMapper {

    // Reader mapping
    @Mapping(source = "profileImage", target = "profileImage", qualifiedByName = "mapMultipartToBytes")
    Reader dtoToEntity(ReaderDTO readerDTO);

    // Login mapping
    @Mapping(source = "profileImage", target = "profileImage", qualifiedByName = "mapBytesToBase64")
    LoginResponseDTO loginToDto(Login login);

    @Mapping(source = "profileImage", target = "profileImage", qualifiedByName = "mapBytesToBase64")
    List<LoginResponseDTO> entityListToDtoList(List<Login> logins);

    @Mapping(target = "profileImageBase64", expression = "java(convertToBase64(reader.getProfileImage()))")
    GetReaderResponseDTO entityToDto(Reader reader);

    List<GetReaderResponseDTO> entityListToDtoList2(List<Reader> readers);

    default String convertToBase64(byte[] image) {
        if (image == null || image.length == 0) {
            return null;
        }
        return Base64.getEncoder().encodeToString(image);
    }
    // Converts MultipartFile to byte[]
    @Named("mapMultipartToBytes")
    default byte[] mapImage(MultipartFile file) {
        try {
            return file != null ? file.getBytes() : null;
        } catch (IOException e) {
            throw new RuntimeException("Failed to convert image", e);
        }
    }

    // Converts byte[] to Base64 string
    @Named("mapBytesToBase64")
    default String mapImageToBase64(byte[] imageBytes) {
        return imageBytes != null ? Base64.getEncoder().encodeToString(imageBytes) : null;
    }
}

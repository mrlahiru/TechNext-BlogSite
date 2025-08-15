package TechNext.TechNext.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpenAIDTO {

    private String model = "gpt-3.5-turbo";
    private List<ChatMessageDTO> messages;
    private double temperature = 0.7;
}

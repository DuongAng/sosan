package ang.lab1.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LocationResponseDTO {
    private Long id;

    private Integer x; //Поле не может быть null

    private Integer y; //Поле не может быть null

    private int z;

    private String name; //Поле не может быть null
}

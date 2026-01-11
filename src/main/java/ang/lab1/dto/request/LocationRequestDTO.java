package ang.lab1.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class LocationRequestDTO {
    private Integer x; //Поле не может быть null

    private Integer y; //Поле не может быть null

    private int z;

    private String name; //Поле не может быть null
}

package ang.lab2.dto.response;

import ang.lab2.domain.Color;
import ang.lab2.domain.Country;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PersonResponseDTO {
    private Long id; //Поле не может быть null, Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически
    private String name; //Поле не может быть null, Строка не может быть пустой
    private CoordinatesResponseDTO coordinates; //Поле не может быть null
    private java.time.LocalDate creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически
    private Color eyeColor; //Поле может быть null
    private Color hairColor; //Поле может быть null
    private LocationResponseDTO location; //Поле может быть null
    private Double height; //Поле не может быть null, Значение поля должно быть больше 0
    private java.time.LocalDate birthday; //Поле может быть null
    private Country nationality; //Поле не может быть null

    private Long createdBy;
}

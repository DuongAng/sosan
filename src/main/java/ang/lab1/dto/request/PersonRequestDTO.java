package ang.lab1.dto.request;


import ang.lab1.domain.Color;
import ang.lab1.domain.Country;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PersonRequestDTO {
    private String name; //Поле не может быть null, Строка не может быть пустой

    private CoordinatesRequestDTO coordinates; //Поле не может быть null

    private Color eyeColor; //Поле может быть null

    private Color hairColor; //Поле может быть null

    private LocationRequestDTO location; //Поле может быть null
    private Double height; //Поле не может быть null, Значение поля должно быть больше 0

    private java.time.LocalDate birthday; //Поле может быть null

    private Country nationality; //Поле не может быть null
}

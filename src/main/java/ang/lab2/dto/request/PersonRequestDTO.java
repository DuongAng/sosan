package ang.lab2.dto.request;

import ang.lab2.domain.Color;
import ang.lab2.domain.Country;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@JacksonXmlRootElement(localName = "Person")  // Định danh phần tử gốc trong XML
public class PersonRequestDTO {
    @JacksonXmlProperty(localName = "name")
    private String name; //Поле не может быть null, Строка не может быть пустой

    @JacksonXmlProperty(localName = "coordinates")
    private CoordinatesRequestDTO coordinates; //Поле не может быть null

    @JacksonXmlProperty(localName = "eyeColor")
    private Color eyeColor; //Поле может быть null

    @JacksonXmlProperty(localName = "hairColor")
    private Color hairColor; //Поле может быть null

    @JacksonXmlProperty(localName = "location")
    private LocationRequestDTO location; //Поле может быть null

    @JacksonXmlProperty(localName = "height")
    private Double height; //Поле не может быть null, Значение поля должно быть больше 0

    @JacksonXmlProperty(localName = "birthday")
    private java.time.LocalDate birthday; //Поле может быть null

    @JacksonXmlProperty(localName = "nationality")
    private Country nationality; //Поле не может быть null
}

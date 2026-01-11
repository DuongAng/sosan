package ang.lab2.dto.request;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@JacksonXmlRootElement(localName = "Persons")  // Định nghĩa thẻ gốc của danh sách
public class PersonListRequestDTO {
    @JacksonXmlElementWrapper(useWrapping = false) // Ngăn danh sách bị bọc thêm thẻ
    private List<PersonRequestDTO> persons;
}

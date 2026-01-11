package ang.lab1.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CoordinatesRequestDTO {
    private double x;

    private Long y; //Поле не может быть null
}


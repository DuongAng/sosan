package ang.lab2.dto.response;

import ang.lab2.domain.ImportStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ImportHistoryResponseDTO {
    private Long id;
    private ImportStatus status;
    private Long userId;
    private Long objectsCount;
}

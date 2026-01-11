package ang.lab2.controller;

import ang.lab2.dto.request.PersonRequestDTO;
import ang.lab2.security.jwt.JwtUtils;
import ang.lab2.service.ImportService;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/import")
@RequiredArgsConstructor
public class ImportController {
    private final ImportService importService;
    private final JwtUtils jwtUtils;

    /**
     * 📌 **Nhập dữ liệu từ file JSON hoặc XML (multipart/form-data)**
     */
    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<String> importStudyGroupsFromFile(@RequestParam("file") MultipartFile file) {
        try {
            String username = jwtUtils.getCurrentUser().getUsername();
            Long result = importService.importStudyGroups(file, username);
            return ResponseEntity.ok("Import successful. Imported objects: " + result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Import failed: " + e.getMessage());
        }
    }

    /**
     * 📌 **Nhập dữ liệu trực tiếp từ JSON hoặc XML trong body**
     */
    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> importStudyGroupsFromBody(@RequestBody String inputData, @RequestHeader("Content-Type") String contentType) {
        try {
            String username = jwtUtils.getCurrentUser().getUsername();
            List<PersonRequestDTO> persons;

            // Kiểm tra Content-Type để xử lý đúng định dạng dữ liệu
            if (contentType.contains("xml")) {
                XmlMapper xmlMapper = new XmlMapper();
                persons = xmlMapper.readValue(inputData, new TypeReference<>() {});
            } else {
                ObjectMapper objectMapper = new ObjectMapper();
                persons = objectMapper.readValue(inputData, new TypeReference<>() {});
            }

            Long result = importService.importStudyGroupsFromList(persons, username);
            return ResponseEntity.ok("Import successful. Imported objects: " + result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Import failed: " + e.getMessage());
        }
    }
}

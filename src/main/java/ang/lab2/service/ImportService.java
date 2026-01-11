package ang.lab2.service;

import ang.lab2.domain.ImportHistory;
import ang.lab2.domain.ImportStatus;
import ang.lab2.dto.request.PersonRequestDTO;
import ang.lab2.dto.response.ImportHistoryResponseDTO;
import ang.lab2.exception.ImportException;
import ang.lab2.exception.NotFoundException;
import ang.lab2.mapper.ImportHistoryMapper;
import ang.lab2.repository.ImportHistoryRepository;
import ang.lab2.security.repository.UserRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportService {
    private final ObjectMapper objectMapper;
    private final ImportHistoryRepository importHistoryRepository;
    private final PersonService personService;
    private final UserRepository userRepository;

    public List<ImportHistoryResponseDTO> getAllImportHistory() {
        return importHistoryRepository.findAll().stream()
                .map(ImportHistoryMapper.INSTANCE::toResponseDTO)
                .toList();
    }

    public List<ImportHistoryResponseDTO> getUsersImportHistory(String username) {
        return importHistoryRepository.findAllByUser_Username(username).stream()
                .map(ImportHistoryMapper.INSTANCE::toResponseDTO)
                .toList();
    }

    @Transactional
    public Long importStudyGroups(MultipartFile file, String username) {
        List<PersonRequestDTO> persons;
        ImportHistory history = new ImportHistory();
        history.setUser(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found")));

        try {
            // Kiểm tra định dạng file
            String contentType = file.getContentType();
            System.out.println("📌 DEBUG: File content type: " + contentType);

            if (contentType != null && contentType.contains("xml")) {
                XmlMapper xmlMapper = new XmlMapper();
                xmlMapper.registerModule(new JavaTimeModule()); // Kích hoạt hỗ trợ LocalDate
                xmlMapper.setDefaultUseWrapper(false); // Ngăn lỗi danh sách bị bọc wrapper

                // Đọc nội dung file XML
                String xmlContent = new String(file.getBytes());
                System.out.println("📌 DEBUG: XML content: \n" + xmlContent);

                persons = xmlMapper.readValue(xmlContent, new TypeReference<List<PersonRequestDTO>>() {});
            } else {
                persons = objectMapper.readValue(file.getInputStream(), new TypeReference<List<PersonRequestDTO>>() {});
            }
        } catch (IOException e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            history.setStatus(ImportStatus.FAILED);
            importHistoryRepository.save(history);
            throw new ImportException("Error parsing the file", e);
        }

        return savePersons(persons, username, history);
    }
    @Transactional
    public Long importStudyGroupsFromList(List<PersonRequestDTO> persons, String username) {
        ImportHistory history = new ImportHistory();
        history.setUser(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found")));

        return savePersons(persons, username, history);
    }

    private Long savePersons(List<PersonRequestDTO> persons, String username, ImportHistory history) {
        try {
            for (PersonRequestDTO mb : persons) {
                personService.createPerson(mb, username);
            }
            long importedCount = persons.size();
            history.setStatus(ImportStatus.SUCCESS);
            history.setObjectsCount(importedCount);
            importHistoryRepository.save(history);
            return importedCount;
        } catch (Exception e) {
            history.setStatus(ImportStatus.FAILED);
            importHistoryRepository.save(history);
            throw new ImportException("Import failed: " + e.getMessage());
        }
    }
}

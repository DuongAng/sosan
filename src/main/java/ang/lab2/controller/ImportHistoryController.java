package ang.lab2.controller;

import ang.lab2.dto.response.ImportHistoryResponseDTO;
import ang.lab2.security.jwt.JwtUtils;
import ang.lab2.service.ImportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/import-history")
@RequiredArgsConstructor
public class ImportHistoryController {
    private final JwtUtils jwtUtils;
    private final ImportService importService;

    @GetMapping("/my")
    public ResponseEntity<List<ImportHistoryResponseDTO>> getUsersImportHistory() {
        String username = jwtUtils.getCurrentUser().getUsername();
        return ResponseEntity.ok(importService.getUsersImportHistory(username));
    }

    @GetMapping
    public ResponseEntity<List<ImportHistoryResponseDTO>> getAllImportHistory() {
        return ResponseEntity.ok(importService.getAllImportHistory());
    }
}
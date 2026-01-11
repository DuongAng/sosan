package ang.lab1.security.service;


import ang.lab1.dto.response.AdminApplicationResponseDTO;
import ang.lab1.exception.NotFoundException;
import ang.lab1.mapper.AdminApplicationMapper;
import ang.lab1.mapper.UserMapper;
import ang.lab1.security.entity.AdminApplication;
import ang.lab1.security.repository.AdminApplicationRepository;
import ang.lab1.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminApplicationService {
    private final AdminApplicationRepository adminApplicationRepository;
    private final UserRepository userRepository;

    public List<AdminApplicationResponseDTO> getAllApplications() {
        return adminApplicationRepository.findAll()
                .stream()
                .map(AdminApplicationMapper.INSTANCE::toAdminApplicationResponseDTO)
                .collect(Collectors.toList());
    }

    public void approveApplication(Long id) {
        AdminApplication application = adminApplicationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Application doesn't exist"));
        userRepository.save(UserMapper.INSTANCE.toUser(application));
        adminApplicationRepository.delete(application);
    }

    public void rejectApplication(Long id) {
        AdminApplication application = adminApplicationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Application doesn't exist"));
        adminApplicationRepository.delete(application);
    }
}
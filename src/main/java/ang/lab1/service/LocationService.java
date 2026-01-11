package ang.lab1.service;

import ang.lab1.domain.Location;
import ang.lab1.dto.response.LocationResponseDTO;
import ang.lab1.exception.NotFoundException;
import ang.lab1.mapper.LocationMapper;
import ang.lab1.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LocationService {
    private final LocationRepository locationRepository;

    public LocationResponseDTO getLocationById(Long id) {
        Optional<Location> optional = locationRepository.findById(id);
        if (optional.isEmpty()) throw new NotFoundException("Location doesn't exist");
        return LocationMapper.INSTANCE.toResponseDTO(optional.get());
    }

    public List<LocationResponseDTO> getAllLocaton() {
        return locationRepository.findAll().stream()
                .map(LocationMapper.INSTANCE::toResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteLocationById(Long id) {
        locationRepository.deleteById(id);
    }
}

package ang.lab2.controller;

import ang.lab2.domain.Color;
import ang.lab2.dto.response.PersonResponseDTO;
import ang.lab2.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/special")
@RequiredArgsConstructor
public class SpecialController {
    private final PersonService personService;

    @GetMapping("/max-location")
    public ResponseEntity<PersonResponseDTO> getPersonWithMaxLocation() {
        return ResponseEntity.ok(personService.getPersonWithMaxLocation());
    }

    @GetMapping("/group-by-eye-color")
    public ResponseEntity<Map<Color, Long>> groupByEyeColor() {
        return ResponseEntity.ok(personService.groupByEyeColor());
    }

    @GetMapping("/name-starts-with")
    public ResponseEntity<List<PersonResponseDTO>> getPersonsByNamePrefix(@RequestParam String prefix) {
        return ResponseEntity.ok(personService.getPersonsByNamePrefix(prefix));
    }

    @GetMapping("/eye-color-percentage")
    public ResponseEntity<Map<Color, Double>> getEyeColorPercentage() {
        return ResponseEntity.ok(personService.getEyeColorPercentage());
    }

    @GetMapping("/hair-color-in-location")
    public ResponseEntity<Long> countPeopleByHairColorInLocation(@RequestParam Color hairColor, @RequestParam String locationName) {
        return ResponseEntity.ok(personService.countPeopleByHairColorInLocation(hairColor, locationName));
    }
}

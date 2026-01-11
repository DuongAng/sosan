package ang.lab2.controller;

import ang.lab2.dto.request.PersonRequestDTO;
import ang.lab2.dto.response.PersonResponseDTO;
import ang.lab2.security.jwt.JwtUtils;
import ang.lab2.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService personService;
    private final JwtUtils jwtUtils;

    @GetMapping
    public ResponseEntity<List<PersonResponseDTO>> getAllPerson() {
        return ResponseEntity.ok(personService.getAllPersons());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponseDTO> getPersonById(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getPersonById(id));
    }

    @PostMapping
    public ResponseEntity<PersonResponseDTO> createPerson(@RequestBody PersonRequestDTO personRequestDTO) {
        String username = jwtUtils.getCurrentUser().getUsername();

        PersonResponseDTO createdPerson = personService.createPerson(personRequestDTO, username);
        return new ResponseEntity<>(createdPerson, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponseDTO> updatePerson(@PathVariable Long id, @RequestBody PersonRequestDTO personRequestDTO) {
        String username = jwtUtils.getCurrentUser().getUsername();

        return ResponseEntity.ok(personService.updatePerson(personRequestDTO, id, username));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PersonResponseDTO> deletePerson(@PathVariable Long id) {
        String username = jwtUtils.getCurrentUser().getUsername();
        personService.deletePerson(id, username);
        return ResponseEntity.noContent().build();
    }
}

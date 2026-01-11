package ang.lab2.service;

import ang.lab2.domain.Color;
import ang.lab2.domain.Location;
import ang.lab2.domain.Person;
import ang.lab2.dto.request.PersonRequestDTO;
import ang.lab2.dto.response.PersonResponseDTO;
import ang.lab2.exception.NotFoundException;
import ang.lab2.mapper.PersonMapper;
import ang.lab2.repository.PersonRepository;
import ang.lab2.security.entity.User;
import ang.lab2.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PermissionService permissionService;
    private final PersonRepository personRepository;
    private final UserRepository userRepository;

    public List<PersonResponseDTO> getAllPersons(){
        return personRepository.findAllByOrderByIdDesc().stream().map(PersonMapper.INSTANCE::toResponseDTO).toList();
    }

    @Transactional
    public PersonResponseDTO getPersonById(long id){
        return personRepository.findById(id).map(PersonMapper.INSTANCE::toResponseDTO).orElseThrow(() ->
                new NotFoundException("Person doesn't exist"));
    }

    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.SERIALIZABLE)
    public PersonResponseDTO createPerson(PersonRequestDTO personRequestDTO, String username) {
        // Kiểm tra nếu bất kỳ trường nào bị null
        if (personRequestDTO.getEyeColor() == null || personRequestDTO.getHairColor() == null ||
                personRequestDTO.getCoordinates() == null || personRequestDTO.getLocation() == null ||
                personRequestDTO.getLocation().getX() == null || personRequestDTO.getLocation().getY() == null ||
                Objects.isNull(personRequestDTO.getLocation().getZ()) || personRequestDTO.getLocation().getName() == null) {
            throw new IllegalArgumentException("Missing required fields: eyeColor, hairColor, coordinates, or location fields.");
        }

        Person entity = PersonMapper.INSTANCE.toEntity(personRequestDTO);

        User user = getUserByUsername(username);
        entity.setCreatedBy(user);

        // Truyền ID thay vì entity
        boolean exists = personRepository.existsPerson(
                entity.getName(),
                entity.getCoordinates().getX(),
                entity.getCoordinates().getY(),
                entity.getEyeColor(),
                entity.getHairColor(),
                entity.getLocation().getX(),
                entity.getLocation().getY(),
                entity.getLocation().getZ(),
                entity.getLocation().getName(),
                entity.getHeight(),
                entity.getBirthday(),
                entity.getNationality()
        );

        if (exists) {
            throw new IllegalStateException("This person already exists!");
        }

        return PersonMapper.INSTANCE.toResponseDTO(personRepository.save(entity));
    }


    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_UNCOMMITTED)
    public PersonResponseDTO updatePerson(PersonRequestDTO personRequestDTO, Long id, String username) {
        Person existingEntity = personRepository.findById(id).orElseThrow(() -> new NotFoundException("Person was not found"));

        User user = getUserByUsername(username);
        permissionService.checkPermission(user, existingEntity);

        PersonMapper.INSTANCE.updatePerson(personRequestDTO, existingEntity);

        Person updated = personRepository.save(existingEntity);

        return PersonMapper.INSTANCE.toResponseDTO(updated);
    }

    @Transactional
    public void deletePerson(Long id, String username) {
        Person person = personRepository.findById(id)
                .orElse(null);
        if (person == null) return;

        User user = getUserByUsername(username);
        permissionService.checkPermission(user, person);

        personRepository.deleteById(id);
    }

    private User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public PersonResponseDTO getPersonWithMaxLocation() {
        List<Person> allPersons = personRepository.findAll();

        // Sử dụng Comparator để so sánh các đối tượng Location (dựa vào equals)
        return allPersons.stream()
                .max((person1, person2) -> {
                    Location loc1 = person1.getLocation();
                    Location loc2 = person2.getLocation();

                    // So sánh các đối tượng Location
                    if (loc1.equals(loc2)) {
                        return 0; // Nếu 2 Location bằng nhau, trả về 0
                    }

                    // Bạn có thể sử dụng các tiêu chí so sánh theo các thuộc tính x, y, z, name.
                    // Ví dụ: So sánh tổng các giá trị x, y, z của Location (hoặc theo bất kỳ tiêu chí nào bạn cần)
                    long total1 = (loc1.getX() != null ? loc1.getX() : 0) +
                            (loc1.getY() != null ? loc1.getY() : 0) +
                            (loc1.getZ() != null ? loc1.getZ() : 0);

                    long total2 = (loc2.getX() != null ? loc2.getX() : 0) +
                            (loc2.getY() != null ? loc2.getY() : 0) +
                            (loc2.getZ() != null ? loc2.getZ() : 0);

                    // So sánh theo tổng giá trị của các thuộc tính
                    return Long.compare(total1, total2); // So sánh tổng location của cả 2 người
                })
                .map(PersonMapper.INSTANCE::toResponseDTO)
                .orElseThrow(() -> new NotFoundException("No person found with the largest location"));
    }



    public Map<Color, Long> groupByEyeColor() {
        return personRepository.findAll().stream()
                .filter(person -> person.getEyeColor() != null)
                .collect(Collectors.groupingBy(Person::getEyeColor, Collectors.counting()));
    }

    public List<PersonResponseDTO> getPersonsByNamePrefix(String prefix) {
        return personRepository.findByNameStartingWith(prefix)
                .stream()
                .map(PersonMapper.INSTANCE::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Map<Color, Double> getEyeColorPercentage() {
        List<Person> allPersons = personRepository.findAll();
        long total = allPersons.size();
        if (total == 0) {
            throw new NotFoundException("No person data available");
        }

        return allPersons.stream()
                .filter(person -> person.getEyeColor() != null)
                .collect(Collectors.groupingBy(Person::getEyeColor,
                        Collectors.collectingAndThen(Collectors.counting(), count -> (count * 100.0) / total)));
    }

    public Long countPeopleByHairColorInLocation(Color hairColor, String locationName) {
        return personRepository.countByHairColorAndLocationName(hairColor, locationName);
    }


}

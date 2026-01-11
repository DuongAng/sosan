package ang.lab2.repository;

import ang.lab2.domain.*;
import ang.lab2.domain.Color;
import ang.lab2.domain.Country;
import ang.lab2.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    List<Person> findAllByOrderByIdDesc();

    Optional<Person> findTopByOrderByLocationXDesc();
    Optional<Person> findTopByOrderByLocationYDesc();
    Optional<Person> findTopByOrderByLocationZDesc();

    @Query("SELECT COUNT(p) > 0 FROM Person p WHERE " +
            "p.name = :name AND " +
            "p.coordinates.x = :coordX AND p.coordinates.y = :coordY AND " +
            "p.eyeColor = :eyeColor AND " +
            "p.hairColor = :hairColor AND " +
            "p.location.x = :locationX AND p.location.y = :locationY AND p.location.z = :locationZ AND " +
            "(p.location.name IS NULL OR p.location.name = :locationName) AND " +
            "p.height = :height AND " +
            "p.birthday = :birthday AND " +
            "p.nationality = :nationality")
    boolean existsPerson(
            @Param("name") String name,
            @Param("coordX") double coordX,
            @Param("coordY") Long coordY,
            @Param("eyeColor") Color eyeColor,
            @Param("hairColor") Color hairColor,
            @Param("locationX") Long locationX,
            @Param("locationY") Long locationY,
            @Param("locationZ") Long locationZ,
            @Param("locationName") String locationName,
            @Param("height") Double height,
            @Param("birthday") java.time.LocalDate birthday,
            @Param("nationality") Country nationality);



    List<Person> findAll();
    List<Person> findByNameStartingWith(String prefix);

    Long countByHairColorAndLocationName(Color hairColor, String locationName);


}

package ang.lab1.domain;

import ang.lab1.security.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "person", uniqueConstraints = {
        @UniqueConstraint(columnNames = {
                "name", "coordinates_id", "eye_color", "hair_color",
                "location", "height", "birthday", "nationality", "user_id"
        })
})
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Check(constraints = "id > 0")
    private Long id; //Значение поля должно быть больше 0, Значение этого поля должно быть уникальным, Значение этого поля должно генерироваться автоматически

    @NotBlank
    @Check(constraints = "name <> ''")
    @Column(nullable = false)
    private String name; //Поле не может быть null, Строка не может быть пустой

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = false, name = "coordinates_id")
    private Coordinates coordinates; //Поле не может быть null

    @Column(nullable = false)
    private LocalDateTime creationDate; //Поле не может быть null, Значение этого поля должно генерироваться автоматически

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Color eyeColor; //Поле не может быть null

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Color hairColor; //Поле не может быть null

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(nullable = true, name = "location")
    private Location location; //Поле может быть null

    @Column(nullable = false)
    @Check(constraints = "height > 0")
    private Double height; //Поле не может быть null, Значение поля должно быть больше 0

    @Column(nullable = false)
    private java.time.LocalDate birthday; //Поле может быть null

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Country nationality; //Поле не может быть null

    @JoinColumn(name = "user_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private User createdBy;

    @PrePersist
    protected void onCreate() {
        this.creationDate = LocalDateTime.now();
    }
}

package ang.lab1.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "location")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long x; //Поле не может быть null

    @Column(nullable = false)
    private Long y; //Поле не может быть null

    private Long z; //Поле не может быть null

    @Column(nullable = true)
    private String name; //Поле может быть null

    @Override
    public boolean equals(Object o){
        if(this  == o) return  true;
        if(o == null || getClass() != o.getClass()) return false;
        Location location = (Location) o;

        return  Objects.equals(x, location.x) &&
                Objects.equals(y, location.x) &&
                Objects.equals(z, location.x) &&
                Objects.equals(name, location.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(x, y, z, name);
    }
}

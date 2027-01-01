package eventmanagement.model;

// Importing Jakarta Persistence annotations to map this class to a database table
import jakarta.persistence.*;
// Importing Lombok annotations to automatically generate boilerplate code (getters, setters, constructors)
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

// @Entity tells Spring Boot that this class represents a table in the database
@Entity
// @Table specifies the actual name of the database table as "events"
@Table(name = "events")
// @Data from Lombok automatically generates getters, setters, toString(), equals(), and hashCode() behind the scenes
@Data
// @NoArgsConstructor generates a constructor with no parameters (required by JPA/Hibernate)
@NoArgsConstructor
// @AllArgsConstructor generates a constructor with all parameters
@AllArgsConstructor
public class Event {

    // @Id marks this field as the primary key of the database table (unique identifier for each row)
    @Id
    // @GeneratedValue specifies that the database should automatically generate and increment this ID (1, 2, 3...)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Represents the title or name of the campus event
    private String title;

    // Represents the detailed description or info about the event
    private String description;

    // Represents the scheduled date of the event using Java's built-in date type
    private LocalDate eventDate;

    // Represents the physical or virtual location where the event takes place
    private String location;
}
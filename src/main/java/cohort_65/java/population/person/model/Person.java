package cohort_65.java.population.person.model;

import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDate;
@Data
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    LocalDate birthDate;
    @Embedded
    Address address;

    protected Person() {}

    public Person(String name, LocalDate birthDate, Address address) {
        this.name = name;
        this.birthDate = birthDate;
        this.address = address;
    }


}

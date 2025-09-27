package cohort_65.java.population.person.dto;

import cohort_65.java.population.person.model.Address;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PersonDto {
    String name;
    LocalDate birthDate;
    Address address;
}

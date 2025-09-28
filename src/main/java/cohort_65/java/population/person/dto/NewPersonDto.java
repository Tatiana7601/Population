package cohort_65.java.population.person.dto;
import lombok.Data;

import java.time.LocalDate;

@Data
public class NewPersonDto {
    String name;
    LocalDate birthDate;
    AddressDto address;
}

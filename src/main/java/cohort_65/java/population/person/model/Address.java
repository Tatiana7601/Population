package cohort_65.java.population.person.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class Address {
    String street;
    String city;
    String zipCode;
}

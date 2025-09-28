package cohort_65.java.population.person.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class Address {
    String street;
    String city;
    int building;

    protected Address() {
    }

    public Address(String city, String street, int building) {
        this.city = city;
        this.street = street;
        this.building = building;
    }
}
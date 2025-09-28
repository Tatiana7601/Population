package cohort_65.java.population.person.dao;

import cohort_65.java.population.person.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}

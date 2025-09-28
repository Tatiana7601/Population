package cohort_65.java.population.person.service;

import cohort_65.java.population.person.dao.PersonRepository;
import cohort_65.java.population.person.dto.NewPersonDto;
import cohort_65.java.population.person.model.Address;
import cohort_65.java.population.person.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public boolean addPerson(NewPersonDto newPersonDto) {

        return runSafe(()->{
            Address address = new Address(
                    newPersonDto.getAddress().getCity(),
                    newPersonDto.getAddress().getStreet(),
                    newPersonDto.getAddress().getBuilding());

            Person person = new Person(newPersonDto.getName(),newPersonDto.getBirthDate(), address );
            personRepository.save(person);
        });
    }


    private boolean runSafe(Runnable action) {
        try{
            action.run();
            return true;
        } catch (Exception ex){
            return false;
        }
    }
}

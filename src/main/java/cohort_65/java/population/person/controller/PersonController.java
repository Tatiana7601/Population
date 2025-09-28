package cohort_65.java.population.person.controller;

import cohort_65.java.population.person.dto.NewPersonDto;
import cohort_65.java.population.person.dto.PersonDto;
import cohort_65.java.population.person.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public PersonDto addPerson(@RequestBody NewPersonDto newPersonDto) {
        return personService.addPerson(newPersonDto);
    }


}

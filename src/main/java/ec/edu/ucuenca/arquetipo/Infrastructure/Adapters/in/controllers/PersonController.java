package ec.edu.ucuenca.arquetipo.Infrastructure.Adapters.in.controllers;

import ec.edu.ucuenca.arquetipo.domain.Models.Entities.Person;
import ec.edu.ucuenca.arquetipo.domain.Ports.In.PersonInPort;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/person")
public class PersonController {

    private PersonInPort personInPort;
    @PostMapping("/create")
    public Person create(@RequestBody Person person) {
        return personInPort.save(person);
    }

}

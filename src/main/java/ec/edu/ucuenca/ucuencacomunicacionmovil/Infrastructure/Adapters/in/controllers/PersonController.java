package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.in.controllers;

import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.Person;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.PersonInPort;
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
        return personInPort.savePerson(person);
    }

}

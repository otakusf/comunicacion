package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.NaturalPersonClassDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.PersonResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "newperson", url = "${msNewPersonUrl}")
public interface NewPersonCom {
    @GetMapping("naturalPerson/findByIdentification/{identificacion}")
    PersonResponseDTO findByIdentification(
            @PathVariable("identificacion") String identificacion,
            @RequestHeader(value = "token") String token
    );
    @GetMapping("naturalPerson/findClassesByIdentification/{identificacion}")
    NaturalPersonClassDTO findClassesByIdentification(
            @PathVariable("identificacion") String identificacion
    );
}

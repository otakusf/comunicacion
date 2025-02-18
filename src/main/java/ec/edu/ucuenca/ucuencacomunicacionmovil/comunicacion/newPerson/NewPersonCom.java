package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.RolPersonDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "msNewPerson", url = "${msNewPerson}", configuration = FeingConfig.class)
public interface NewPersonCom {
    @GetMapping("naturalPerson/findClassesByIdentification/{identification}")
    RolPersonDTO getRoles(
            @PathVariable("identification") String identification
    );
}

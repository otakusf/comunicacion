package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.dinarp;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.dinarp.dto.AcademicDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.DinarpConfig;

@FeignClient(name = "dinarp", url = "${msDinarpURL}", configuration = DinarpConfig.class)
public interface DinarpClient {
    @GetMapping("person/findByIdentification/{identification}")
    AcademicDTO getPersonDataById(@PathVariable("identification") String identification);

    @GetMapping("person/force/{identification}")
    AcademicDTO forceGetPersonDataById(@PathVariable("identification") String identification);
}

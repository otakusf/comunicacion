package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.Alumni;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.AlumniDegreeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.AlumniUcuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(value = "newAlumni", url = "${msNewAlumniUrl}", configuration = FeignConfig.class)
public interface NewAlumniCom {
    @GetMapping("/v2/alumni/identification/{identification}")
    Alumni getAlumni(
            @PathVariable("identification") String identification);

    @GetMapping("/v2/alumni/newDinarp/{identification}")
    List<AlumniUcuencaID> getAlumniData(
            @PathVariable("identification") String identification);

    @GetMapping("/v2/alumni/identification/{identification}/degrees")
    List<AlumniDegreeDTO> getAlumniDegrees(
            @PathVariable("identification") String identification);
}

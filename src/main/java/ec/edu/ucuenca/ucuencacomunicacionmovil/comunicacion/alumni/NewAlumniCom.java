package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.Alumni;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.DegreeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.AlumniUcuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(value = "newAlumni", url = "${msNewPerson}", configuration = FeignConfig.class)
public interface NewAlumniCom {
    @GetMapping("alumni/identification/{identification}")
    Alumni getAlumni(
            @PathVariable("identification") String identification);

    @GetMapping("dinarpTitle/{identification}")
    List<AlumniUcuencaID> getAlumniData(
            @PathVariable("identification") String identification);

    @GetMapping("degree/identification/{identification}")
    List<DegreeDTO> getAlumniDegrees(
            @PathVariable("identification") String identification);
}

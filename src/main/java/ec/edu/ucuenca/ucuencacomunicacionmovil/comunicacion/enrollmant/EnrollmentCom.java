package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.enrollmant;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "matricula", url = "${msMatriculaUrl}")
public interface EnrollmentCom {

    @GetMapping("estructuraCurricularXEstudiante/estadoEstructuraCurricularUcuencaId/unidad/0/estudiante/{idStudent}")
    public ApiRes getFacultyCareer(@PathVariable(value = "idStudent") Long idStudent, @RequestHeader(value = "token")String token);

}

package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.EmployeeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.RolPersonDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.StudentDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "msNewPerson", url = "${msNewPerson}", configuration = FeingConfig.class)
public interface NewPersonCom {
    @GetMapping("naturalPerson/findClassesByIdentification/{identification}")
    RolPersonDTO getRoles(
            @PathVariable("identification") String identification
    );

    @GetMapping("student/findByIdentification/{identificacion}")
    List<StudentDTO> searchStudentByIdentification(@PathVariable("identificacion") String identificacion,
                                                   @RequestHeader("token") String token);

    @GetMapping("employee/findByIdentification/{identificacion}")
    List<EmployeeDTO> searchEmployeeByIdentification(@PathVariable("identificacion") String identificacion,
                                                     @RequestHeader("token") String token);
}

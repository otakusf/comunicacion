package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.PersonDataUcuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.AcademicDataDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.NaturalPersonClassDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.PersonResponseDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.StudentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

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

    @GetMapping("student/findByIdentification/{identificacion}")
    List<StudentDTO> searchStudentByIdentification(@PathVariable("identificacion") String identificacion,
                                                   @RequestHeader("token") String token);

    @GetMapping("naturalPerson/findByIdentificationUCUENCAID/{identificacion}")
    PersonDataUcuencaID searchInformationUCuencaIDByIdentification(
            @PathVariable("identificacion") String identificacion,
            @RequestHeader("token") String token
    );

}

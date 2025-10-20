package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.Alumni;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.AlumniUcuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model.DegreeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.AcademicDataDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.BannerDataInformationDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.EmployeeDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.NaturalPersonDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.NaturalPersonDetailDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.PersonIdentificationDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.RolPersonDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.StudentDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.newPerson.dto.*;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person.model.AcademicDataDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Map;

@FeignClient(name = "msNewPerson", url = "${msNewPerson}", configuration = FeingConfig.class)
public interface NewPersonCom {
        @GetMapping("naturalPerson/findClassesByIdentification/{identification}")
        RolPersonDTO getRoles(
                        @PathVariable("identification") String identification);

        @GetMapping("student/findByIdentification/{identificacion}")
        List<StudentDTO> searchStudentByIdentification(@PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("student/findByInstitutionalEmail/{institutionalEmail}")
        List<StudentDTO> searchStudentByInstitutionalEmail(
                        @PathVariable("institutionalEmail") String institutionalEmail,
                        @RequestHeader("token") String token);

        @GetMapping("employee/findByBannerId/{bannerId}")
        List<EmployeeDTO> searchEmployeeByBannerId(@PathVariable("bannerId") String bannerId,
                        @RequestHeader("token") String token);

        @GetMapping("employee/findByIdentification/{identificacion}")
        List<EmployeeDTO> searchEmployeeByIdentification(@PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findById/{personId}")
        NaturalPersonDTO getPersonaPorId(@PathVariable long personId,
                        @RequestHeader(value = "token") String token);

        @GetMapping("naturalPerson/findByIdentification/{identification}")
        NaturalPersonDTO getPersonaPorIdentification(
                        @PathVariable("identification") String identification,
                        @RequestHeader(value = "token") String token);

        @PutMapping("naturalPerson/updatePhotoByIdentification/{identification}")
        void updateImage(@PathVariable("identification") String identification,
                        @RequestHeader(value = "token") String token,
                        @RequestBody Map<String, String> body);

        @GetMapping("naturalPerson/findDetailDTOByIdentification/{identificacion}")
        NaturalPersonDetailDTO searchNaturalPersonDetailByIdentification(
                        @PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByIdentification/{identificacion}")
        NaturalPersonDTO searchNaturalPersonByIdentification(@PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByBannerIdBasicDTO/{bannerId}")
        BannerDataInformationDTO searchNaturalPersonByBannerId(@PathVariable("bannerId") String bannerId,
                        @RequestHeader("token") String token);

        @GetMapping("identificationType/findById/{typeId}")
        PersonIdentificationDTO searchIdentificationTypeById(@PathVariable("typeId") Long identificationTypeId,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByEmailAcademicDataDTO/{email}")
        UniversityMemberDTO getPersonByEmail(@PathVariable("email") String email,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByIdentificationAcademicDataDTO/{identificacion}")
        AcademicDataDTO findByIdentificationAcademicDataDTO(@PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByIdentificationAcademicDataDTO/{identification}")
        AcademicDataDTO searchAcademicDataByIdentification(
                        @PathVariable("identification") String identification,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByIdentificationAcademicDataDTO/{identificacion}")
        AcademicDataDto findAcademicDataByIdentification(
                        @PathVariable("identificacion") String identificacion,
                        @RequestHeader("token") String token);

        @GetMapping("legalEntity/findById/{id}")
        LegalEntityDto findLegalEntityById(@PathVariable("id") Long id, @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByEmailAcademicDataDTO/{email}")
        UniversityMemberDTO getPersonByEmail(@PathVariable("email") String email,
                        @RequestHeader("token") String token);

        @GetMapping("naturalPerson/findByIdentificationsBasicDTO")
        List<NaturalPersonBasicDTO> findByIdentificationsBasicDTO(
                        @RequestHeader("token") String token,
                        @RequestBody List<String> body);

        @GetMapping("naturalPerson/findByIds")
        List<NaturalPersonDTO> findByIds(
                        @RequestHeader("token") String token,
                        @RequestBody List<Long> body);

        @GetMapping("/student/findByIdentification/{identification}")
        List<StudentDTO> getStudentByIdentification(
                        @RequestHeader("token") String token,
                        @PathVariable("identification") String identification);

        @GetMapping("/student/findByBannerId/{identification}")
        List<StudentDTO> getStudentByBannerId(
                        @PathVariable("identification") String identification, @RequestHeader("token") String token);

        @GetMapping("alumni/identification/${identification}")
        Alumni getAlumni(@PathVariable("identification") String identification);

        @GetMapping("degree/identification/${identification}")
        List<DegreeDTO> getDegrees(@PathVariable("identification") String identification);

        @GetMapping("dinarpTitle/{identification}")
        List<AlumniUcuencaID> getDinarpDegrees(@PathVariable("identification") String identification);
}

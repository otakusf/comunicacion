package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.*;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.periodo.CourseDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.BannerConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "ComponentsBanner", url = "${componentsBannerUrl}", configuration = BannerConfig.class)
public interface ComponentsBannerCom {

    @PostMapping("SZWSCEDU/integracionEducacionContinua")
    public ECBannerResDto postContinuingEducationEnrollment(@RequestBody ComEnrollmentBannerDto enrollmentBannerDto);

    @GetMapping("SZWSCEDU/activeCRN")
    List<ContinuingEducationCourse> getActiveCRN(@RequestParam("term") String term);

    @GetMapping("SZWSCEDU/activeCRN")
    List<ContinuingEducationCourse> getCourseByCRN(@RequestParam("term") String term, @RequestParam("crn") String crn);

    @GetMapping("SZWSLBHD/faculty_student")
    public List<StudentRegistrationDTO> fetchAllCurrentStudentsWithRegistration();

}

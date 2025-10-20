package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.*;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto.periodo.CourseDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.BannerTokenConfig;

import feign.Headers;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "Banner", url = "${authBannerUrl}", configuration = BannerTokenConfig.class)
public interface BannerCom {
        @PostMapping("auth")
        String getToken(@RequestHeader("Authorization") String token);

        @GetMapping("api/svq-cuenca-x-stac")
        List<CalificacionBanner> getCalificaciones(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-gcom")

        List<TipoComponenteCalificacion> getTipoComponente(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-ifma")
        List<InformacionAcademicaEstudianteBanner> getInformacionAcademica(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-ifms")
        List<StudentInfoDTO> getInformacionEstudiante(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-ifma")
        List<InformacionAcademicaEstudianteBanner> getInformacionAcademicaV2(
                        @RequestParam("criteria") String criteria);

        @GetMapping("api/svq-cuenca-x-coll")
        List<FacultyDataDTO> getFacultyInformation(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-coll")
        @Headers("Accept: application/vnd.hedtech.integration.v1.0.0+json")
        List<FacultyDataDTO> getFacultyInformationV2(
                        @RequestParam("criteria") String criteria);

        @GetMapping("/api/svq-cuenca-x-coll")
        @Headers("Accept: application/vnd.hedtech.integration.v1.0.0+json")
        List<FacultyDataDTO> getAllFaculty();

        @GetMapping("api/svq-cuenca-x-prle")
        List<CarreraBanner> getCarrera(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-prle")
        @Headers("Accept: application/vnd.hedtech.integration.v1.0.0+json")
        List<CarreraBanner> getCarreraV2(
                        @RequestParam("criteria") String criteria);

        @GetMapping("api/svq-cuenca-x-prle")
        List<CarreraBanner> getAllPrograms(
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-stuc")
        @Deprecated(forRemoval = true, since = "2026-11-01")
        List<EstructuraCurricularBanner> getEstructuraCurricular(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-stuc")
        @Headers({
                        "Accept: application/vnd.hedtech.integration.v1.0.0+json",
                        "Content-Type:  application/vnd.hedtech.integration.v1.0.0+json"
        })
        List<EstructuraCurricularBanner> getEstructuraCurricularV2(
                        @RequestParam("criteria") String criteria);

        @GetMapping("api/svq-cuenca-x-avac")
        List<AvanceAcademicoBanner> getAvanceAcademico(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-prec")
        List<AuxInfoCourseDTO> getAuxCourseInfo(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("api/svq-cuenca-x-hstu")
        ExternalScheduleDTO[] getScheduleStudent(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType

        );

        @GetMapping("/api/buildings")
        List<BuildingDTO> getAllBuildings(

                        @RequestHeader("Authorization") String bearerToken

        );

        @GetMapping("/api/svq-cuenca-x-camp")
        List<CampusDTO> getAllCampus(

                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/svq-cuenca-x-bldg")
        List<CampBuildingDTO> getCampusWithBuildings(
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/svq-cuenca-x-hdoc")
        List<TeacherScheduleDTO> getScheduleTeacher(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/academic-periods")
        List<CourseDto> getPeriodCourses(
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestParam("criteria") String criteria);

        @GetMapping("/api/svq-cuenca-x-schd")
        List<ComponenteAprendizajeDTO> getComponenteAprendizaje(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/svq-cuenca-x-levl")
        List<NivelAcademicoDTO> getNivelAcademico(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/svq-cuenca-x-levl")
        List<NivelAcademicoDTO> getAllNivelesAcademicos(
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/academic-periods")
        List<CourseDto> getAllPeriodCourses(
                        @RequestHeader("Authorization") String bearerToken);

        @GetMapping("/api/svq-cuenca-x-schd")
        List<ComponenteAprendizajeDTO> getAllComponenteAprendizaje(
                        @RequestHeader("Authorization") String bearerToken,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType,
                        @RequestHeader("returnedMediaType") String returnedMediaType);

        @GetMapping("/api/persons")
        List<CredentialsDTO> getAllCredentials(
                        @RequestParam("criteria") String criteria,
                        @RequestHeader("Authorization") String token,
                        @RequestHeader("Accept") String accept,
                        @RequestHeader("Content-Type") String contentType);

        @GetMapping("/api/svq-cuenca-x-igmc")
        List<MallaCarreraDto> getMalla(
                        @RequestParam("criteria") String criteria);

}

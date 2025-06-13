package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.dto.UCuencaIDDTOResponse;

@FeignClient(name = "msUCuencaIDURL", url = "${msUCuencaIDURL}")
public interface alumniUCuencaCom {

    @GetMapping("ucuencaidAlumni/buscarImagen/{identificacion}")
    public ApiRes imageForAlumniAppUcuencaID(
            @PathVariable(value = "identificacion") String identificacion);

    @GetMapping("ucuencaidAlumni/UcuencaIDAlumniParApp/{identificacion}")
    public ApiRes UcuencaIdAlumniWithDataForApp(
            @PathVariable(value = "identificacion") String identificacion);

}

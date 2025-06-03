package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.apiGmail.ApiRes;



@FeignClient(name = "msUCuencaIDURL", url = "${msUCuencaIDURL}")
public interface alumniUCuencaCom {
        
        @GetMapping("ucuencaidAlumni/buscarImagen/{identificacion}")
        public ApiRes imageForAlumniAppUcuencaID(
        @PathVariable(value = "identificacion") String identificacion);
        
        @GetMapping("ucuencaidAlumni/UcuencaIDAlumniParApp/{identificacion}")
        public ApiRes UcuencaIdAlumniWithDataForApp(
        @PathVariable(value = "identificacion") String identificacion);

}

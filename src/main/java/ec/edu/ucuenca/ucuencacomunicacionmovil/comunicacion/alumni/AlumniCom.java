package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;


@FeignClient(name = "msAlumni", url = "${msAlumni}")
public interface alumniCom {

        @GetMapping("datosAlumni/buscarAlumniPorCorreo/{correo}")
        public ApiRes getUcuencaIdAlumniIfExistsIdAndEmail(
        @PathVariable("correo") String correo);
    
        @GetMapping("datosAlumni/buscarPorIdentificacion/{identificacion}")
        public ApiRes searchAlumniByIdForApp(
                @PathVariable("identificacion") String identificacion);
}

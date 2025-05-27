package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ApiResponse;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model.EmployeeDataInformation;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model.ServidoresActivosUcuencaIDDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(
        value = "as400",
        url = "${msAs400Url}",
        configuration = FeignConfig.class
)
public interface As400Com {
    @GetMapping("/mostrarDatosServidor/{identificacion}")
    ApiResponse<EmployeeDataInformation> getDataServer(
            @PathVariable("identificacion") String identificacion,
            @RequestHeader(value = "token") String token
    );

    @GetMapping("/listarTodosLosServidores")
    ApiResponse<List<EmployeeDataInformation>> getAllServer(
            @RequestHeader(value = "token") String token
    );

    @GetMapping("/listarServidoresUltimaAccionValida")
    List<ServidoresActivosUcuencaIDDTO> getActiveServers(
            @RequestHeader(value = "token") String token
    );
}

package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties.FeignClientConfiguration;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.dto.UCuencaIDDTOResponse;

import java.util.Map;

@FeignClient(name = "msUcuencaIdClient", url = "${msUcuencaIdUrl}", configuration = FeignClientConfiguration.class)
public interface UcuencaIdClient {

    @PostMapping("globalUcuencaID/createUcuencaID/{identification}/{role}/{period}")
    UCuencaIDDTOResponse createGlobalID(
            @PathVariable("identification") String identification,
            @PathVariable("role") String role,
            @PathVariable("period") int period);

    @GetMapping("globalUcuencaID/searchUCuencaIDByAllRolesIdentification/{identification}")
    UCuencaIDDTOResponse searchGlobalID(
            @PathVariable("identification") String identification);

    @GetMapping(value = "globalUcuencaID/generateQR/{identification}", produces = MediaType.IMAGE_PNG_VALUE)
    ResponseEntity<byte[]> generateImageWithQR(@PathVariable String identification);

    @GetMapping("globalUcuencaID/getAlumniUcuencaID/{identification}")
    ResponseEntity<Map<String, Boolean>> getAlumniUcuencaID(@PathVariable String identification);

    @PutMapping("globalUcuencaID/toggleAlumniUcuencaID/{identification}")
    Map<String, Boolean> toggleUcuencaId(
            @PathVariable("identification") String identification);
}

package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.Impl;

import ec.edu.ucuenca.docentes_migracion.dto.ServidorSGPDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.As400Com;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ucuencaID.ApiRes;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class As400ComImpl {
    private final As400Com as400Com;

    public Map<String, String> getDataServer(String identificacion, String token, String rol) {
        ApiRes res = as400Com.getDataServer(identificacion, token);
        if(res.getStatus().equals("OK")) {
            ServidorSGPDTO servidorSGPDTO =  (ServidorSGPDTO) res.getObjeto();
            Map<String, String> map = Map.of(
                    "position", servidorSGPDTO.getServidorSGP().getCargoSGP().getDescripcion(),
                    "dependency", servidorSGPDTO.getServidorSGP().getDependenciaSGP().getDescripcion(),
                    "role", rol
            );
            return map;
        }else{
            return null;
        }
    }

}

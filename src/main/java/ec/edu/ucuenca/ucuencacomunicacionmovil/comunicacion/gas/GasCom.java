package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = "gas", url = "https://cdsdesarrollo.ucuenca.edu.ec/ms/gas/")
public interface GasCom {
}

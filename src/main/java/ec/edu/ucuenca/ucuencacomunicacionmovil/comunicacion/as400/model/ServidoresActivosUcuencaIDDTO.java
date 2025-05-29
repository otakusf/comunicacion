package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.as400.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ServidoresActivosUcuencaIDDTO {
    private String cedula;
    private BigDecimal tipoServidor;
}


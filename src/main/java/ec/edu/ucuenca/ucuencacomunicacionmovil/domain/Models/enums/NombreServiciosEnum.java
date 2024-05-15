package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.enums;

import lombok.Getter;

@Getter
public enum NombreServiciosEnum {
    MS_UNIDAD_OFERTA("M1", "MICRO SERVICIO DE OFERTA"),
    MS_UCUENCAID("M2", "MICRO SERVICIO DE UCuencaID"),
    MS_ALUMNI("M3", "MICRO SERVICIO DE ALUMNI"),
    MS_CONFIGURACION_PERSONAS("M8", "MICRO SERVICIO DE PERSONAS.");

    private String code;
    private String description;

    NombreServiciosEnum(String code, String description){
        this.code = code;
        this.description = description;
    }


}

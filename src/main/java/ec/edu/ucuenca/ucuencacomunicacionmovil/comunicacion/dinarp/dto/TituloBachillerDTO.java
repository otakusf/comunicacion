package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.dinarp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TituloBachillerDTO {
    private String cedula;
    private String nombre;
    private String institucion;
    private String nombreTitulo;
    private String especialidad;
    private String numeroRefrendacion;
    private String codigoRefrendacion;
    private String fechaGrado;
}

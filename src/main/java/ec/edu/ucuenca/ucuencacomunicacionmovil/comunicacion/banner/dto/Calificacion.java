package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Calificacion {
    private String bannerId;
    private String codPeriodo;
    private String codTipPeriodo;
    private String codNivel;
    private String codNrc;
    private String codMateria;
    private String codCurso;
    private String nombreAsignatura;
    private List<ComponenteCalificacion> componentesCalificacion;
    private Double calificacionFinal;
}

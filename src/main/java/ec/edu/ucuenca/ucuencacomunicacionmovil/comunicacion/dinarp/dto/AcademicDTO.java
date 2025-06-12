package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.dinarp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AcademicDTO {
    private String id;
    private String cedula;
    private String msgDisponibleDatos;
    private String msgRegistroCivil;
    private String msgSenescyt;
    private String msgMinisterio;
    private String msgCne;
    private String msgMremh;
    private String msgUrs;
    private String msgMsp;
    private String msgMineduc;
    private String msgDemografico;
    private String msgSeps;
    private String createdDate;
    private String modifiedDate;
    private List<DemograficoDTO> demograficos;
    private List<TituloDTO> titulos;
    private List<TituloBachillerDTO> titulosBachiller;
    private List<SepsDTO> seps;
}

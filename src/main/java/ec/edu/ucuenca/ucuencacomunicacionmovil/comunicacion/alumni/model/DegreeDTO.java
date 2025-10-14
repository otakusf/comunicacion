package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alumni.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DegreeDTO {
    private Long degreeId;
    private Long degreeTypeId;
    private String institution;
    private String name;
    private String recordNumber;
    private String career;
    private String faculty;
    private Integer graduationYear;
    private Long naturalPersonId;
}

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
public class AlumniDegreeDTO {
    private Long alumniId;
    private Long academicDegreeId;
    private String institution;
    private Integer graduationYear;
    private String title;
    private Long educationLevelId;
}

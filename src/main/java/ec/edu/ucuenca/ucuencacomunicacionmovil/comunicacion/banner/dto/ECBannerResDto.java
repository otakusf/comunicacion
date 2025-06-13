package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.banner.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ECBannerResDto {
    private String id;
    private String crn;
    private String payOrder;
    private String program;
    private String recieprNo;
    private String status;
    private String errorMsg;
}

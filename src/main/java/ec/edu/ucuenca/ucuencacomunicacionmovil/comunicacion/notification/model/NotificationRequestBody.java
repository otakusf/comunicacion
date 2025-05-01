package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.notification.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequestBody {

    private Integer notificationId;
    private String campus;
    private DataBody data;
    private List<String> users;

}

package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users.dto.UserDataByEmailDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.users.dto.UsersDataDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Class UsersCom by generate communication with system Users Active Directory
 *
 * @author jonnathan.valdez
 * @version 1.0
 */
@FeignClient(value = "users", url = "${msUsersUrl}")
public interface UsersCom {
    @GetMapping("accounts/getUserByPersonalIdentification")
    UsersDataDTO getUserByPersonalIdentification(
            @Param("personalIdentification") String personalIdentification,
            @RequestHeader("token") String token
    );

    @GetMapping("students/getStudentByEmail")
    UserDataByEmailDTO getStudentByEmail(
            @RequestParam("email") String email,
            @RequestHeader("token") String token
    );
}
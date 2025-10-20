package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.ApiResponse;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas.dto.request.RemoveUserAccessRequestDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas.dto.request.UserRolUnitRequestDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.gas.dto.response.UserRolUnitResponseDto;
import ec.edu.ucuenca.ucuencacomunicacionmovil.configuration.FeingConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "newgas", url = "${url.newGas}", configuration = FeingConfig.class)
public interface NewGasCom {

    @PostMapping("/userRoleUnit/create")
    /**
     * @apiNote Allow to asign a user to a role and unit
     * @param userRolUnitDto the user role unit request dto
     * @return ApiResponse<UserRolUnitResponseDto> the user role unit response dto
     */
    ApiResponse<UserRolUnitResponseDto> assingRoleToUser(@RequestBody UserRolUnitRequestDto userRolUnitDto, @RequestHeader("token") String token);


    @DeleteMapping("/userRoleUnit/removeRoleAssignment")
    /**
     * @apiNote Allow remove a user access
     * @param removeUserAccessRequestDto body request
     * @return  successful message
     */
    ApiResponse<String> removeRoleAssignment(@RequestBody RemoveUserAccessRequestDto removeUserAccessRequestDto, @RequestHeader("token") String token);
}

package ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Ports.In.gas;

import com.google.gson.JsonArray;
import ec.edu.ucuenca.ms_app_ucuenca.dto.MenuDTO;
import ec.edu.ucuenca.ms_app_ucuenca.dto.RolDTO;

import java.util.List;

public interface GasInPort {
    public List<RolDTO> listarPorIdAplicativo(String idAplicativo);
    public List<MenuDTO> listarArbolPorIdRol(String idRol);
    public List<RolDTO> extraerRoles(JsonArray rolesArray);
    public List<MenuDTO> extraerMenu(JsonArray MenusArray);
}

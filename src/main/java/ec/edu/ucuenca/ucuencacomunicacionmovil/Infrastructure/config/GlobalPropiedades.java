package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.config;

public class GlobalPropiedades {
    public final String URL_PROPIEDADES;
    public GlobalPropiedades(){
        if (System.getProperty("os.name").toUpperCase().startsWith("WIN")){
            System.out.println("============ lee si existe archivo configuracion en Windows ============");
            URL_PROPIEDADES = "C:/Propiedades/comunicacionSGAGeneric.properties";
        }
        else if (System.getProperty("os.Name").toUpperCase().startsWith("MAC OS")) {
            System.out.println("============ lee si existe archivo configuracion en Mac ============");
            URL_PROPIEDADES = "/Users/Microservicio/share/comunicacionSGAGeneric.properties"; // Ajusta la ruta según sea necesario
        } else {
            URL_PROPIEDADES = "/usr/Microservicio/share/comunicacionSGAGeneric.properties";
        }
    }
}

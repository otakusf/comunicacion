package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.config;

public class GlobalPropiedades {
    public final String URL_PROPIEDADES;
    public GlobalPropiedades(){

        if (System.getProperty("os.name").toUpperCase().startsWith("WIN")){
            System.out.println("============ lee si existe archivo configuracion en Windows ============");
            URL_PROPIEDADES = "C:/Propiedades/comunicacionMovilGeneric.properties";
        }
        else if (System.getProperty("os.name").toUpperCase().startsWith("MAC OS")) {
            System.out.println("============ lee si existe archivo configuracion en Mac ============");
            URL_PROPIEDADES = "/Users/udtic/usr/Microservicio/share/comunicacionMovilGeneric.properties";
        } else
        {
            URL_PROPIEDADES = "/usr/Microservicio/share/comunicacionMovilGeneric.properties";
        }
    }
}

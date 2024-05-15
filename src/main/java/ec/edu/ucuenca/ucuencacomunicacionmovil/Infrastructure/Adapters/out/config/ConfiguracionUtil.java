package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.config;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.config.GlobalPropiedades;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class ConfiguracionUtil {
    private static GlobalPropiedades globalProperties = new GlobalPropiedades();
    public static final String VAR_IP_UCUENCAID;
    public static final String VAR_IP_MS_PERSONAS;
    public static final String VAR_IP_MS_ALUMNI;


    private static Properties propertiesConfiguracion = new Properties();

    static {
        System.out.println("Llamando a ConfiguracionUtil");
        try {
           if (Files.exists(Paths.get(globalProperties.URL_PROPIEDADES))){
               System.out.println("============ propiedades de comunicacion recuperdas del Servidor ============");
               propertiesConfiguracion.load(new FileInputStream(globalProperties.URL_PROPIEDADES));
           }else {
               System.out.println("============ propiedades de comunicacion recuperdas del M.S. ============");
               String filename = "comunicacionMovilGeneric.properties";
               propertiesConfiguracion.load(ConfiguracionUtil.class.getClassLoader().getResourceAsStream(filename));
           }
           VAR_IP_UCUENCAID = propertiesConfiguracion.getProperty("ipMSUCuencaID");
           VAR_IP_MS_PERSONAS = propertiesConfiguracion.getProperty("ipMSPersona");
           VAR_IP_MS_ALUMNI = propertiesConfiguracion.getProperty("ipMSAlumni");
        } catch (IOException e) {
            throw new RuntimeException("Error al leer el archivo Configuracion Propiedades Comunicacion. " + globalProperties.URL_PROPIEDADES);
        }

    }
}

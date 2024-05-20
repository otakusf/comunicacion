package ec.edu.ucuenca.ucuencacomunicacionmovil.configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UrlSupplier {
    public static String getUrlFromFile(String filePath) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath))).trim();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

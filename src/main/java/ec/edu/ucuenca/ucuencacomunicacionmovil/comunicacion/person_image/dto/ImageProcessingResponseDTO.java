package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person_image.dto;

import java.util.Map;

import lombok.Data;

@Data
public class ImageProcessingResponseDTO {

    private String code;
    private Map<String, ProcessedImageDTO> processedImages;
    private String message;
    private Integer totalImagesCreated;
    private String originalFilename;

}

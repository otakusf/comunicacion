package ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alfresco;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.alfresco.dto.ResponseAlfrescoDTO;
import ec.edu.ucuenca.ucuencacomunicacionmovil.comunicacion.person_image.dto.ImageProcessingResponseDTO;
import feign.Headers;

@FeignClient(value = "alfresco", url = "${msAlfrescoUrl}")
public interface AlfrescoCom {
    /**
     * Method for upload Image or file to system alfresco and generate new id image
     * for idenification
     * 
     * @param file    this is file for identification transfer
     * @param carpeta this is name folder for save file
     * @return ResponseAlfrescoDto with response of endpoint
     */
    @PostMapping(value = "/documentos/cargar_archivo/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Headers("Content-Type: multipart/form-data")
    ResponseAlfrescoDTO uploadImage(@RequestPart("file") MultipartFile file, @RequestPart("carpeta") String carpeta);

    @PostMapping(value = "/documentos/uploadMultiresPersonImage", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Headers("Content-Type: multipart/form-data")
    ImageProcessingResponseDTO uploadMultiresPersonImage(@RequestPart("file") MultipartFile file,
            @RequestPart("metadata") String metadata);

}

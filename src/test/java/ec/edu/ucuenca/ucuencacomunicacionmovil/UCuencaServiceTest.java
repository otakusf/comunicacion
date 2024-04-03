package ec.edu.ucuenca.ucuencacomunicacionmovil;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.UCuencaIDMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.services.ucuencaid.impl.UCuencaIDServiceImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import okhttp3.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
public class UCuencaServiceTest {
    @Mock
    private OkHttpClient client;

    @Mock
    private UCuencaIDMapperImpl mapper;

    @InjectMocks
    private UCuencaIDServiceImpl service;

    @BeforeEach
    public void setUp() {
        client = mock(OkHttpClient.class);
        mapper = new UCuencaIDMapperImpl();
        service = new UCuencaIDServiceImpl("https://cdsdesarrollo.ucuenca.edu.ec/ms/ucuencaid/api", client, mapper, "");
    }

    @Test
    public void testObtenerUCuencaIDMasReciente() throws Exception {
        // Preparar
        String identificacion = "12345";
        String jsonResponse = "{\n" +
                "    \"status\": \"OK\",\n" +
                "    \"message\": null,\n" +
                "    \"objeto\": [\n" +
                "        {\n" +
                "            \"codigo\": \"HEEAKF\",\n" +
                "            \"identificacion\": \"0107100265\",\n" +
                "            \"fechaEmision\": \"2023-04-10\",\n" +
                "            \"fechaCaducidad\": \"2024-02-29\",\n" +
                "            \"vigente\": false,\n" +
                "            \"firma\": \"firma###=\"\n" +
                "        }\n" +
                "    ]\n" +
                "}";



        Response response = mock(Response.class);
        ResponseBody responseBody = mock(ResponseBody.class);

        when(response.body()).thenReturn(responseBody);
        when(responseBody.string()).thenReturn(jsonResponse);
        Call call = mock(Call.class);
        when(call.execute()).thenReturn(response);
        when(client.newCall(any(Request.class))).thenReturn(call);


        // Actuar
        UCuencaID result = service.obtenerUCuencaIDMasReciente(identificacion);

        // Afirmar
        assertNotNull(result, "No puedo ser null"); // Ajusta esta parte según cómo esperas trabajar con los resultados en tu implementación actual
        assertEquals("HEEAKF", result.getCodigo(), "Los códigos mapeados no coincide con el esperado");
        assertEquals("0107100265", result.getIdentificacion(), "Las identifaciones mapeadas no coincide con el esperado");
        assertEquals("2023-04-10", result.getFechaEmision(), "Las fechas de emisión mapeadas no coincide con el esperado");
        assertEquals("2024-02-29", result.getFechaCaducidad(), "Las fechas de caducidad mapeadas no coincide con el esperado");
        assertEquals(false, result.getVigente(), "La vigentes mapeadas no coincide con el esperado");
        assertEquals("firma###=", result.getFirma(), "Las firmas mapeadas no coincide con el esperado");
    }
}



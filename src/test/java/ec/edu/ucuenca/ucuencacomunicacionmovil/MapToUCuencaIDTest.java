package ec.edu.ucuenca.ucuencacomunicacionmovil;

import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.UCuencaIDMapper;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.mappers.ucuencaid.impl.UCuencaIDMapperImpl;
import ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.external.models.dto.ucuencaid.ExternalUCuencaID;
import ec.edu.ucuenca.ucuencacomunicacionmovil.domain.Models.Entities.ucuencaid.UCuencaID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class MapToUCuencaIDTest {

    @Mock
    private UCuencaIDMapper mapper;

    @BeforeEach
    void setUp() {
        // Inicializa los mocks anotados en esta instancia de prueba
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testMapToUCuencaID() {
        // Preparar
        ExternalUCuencaID externalUCuencaID = new ExternalUCuencaID();
        externalUCuencaID.setCodigo("HEEAKF");
        externalUCuencaID.setIdentificacion("0107100000");
        externalUCuencaID.setFechaEmision("2023-04-10");
        externalUCuencaID.setFechaCaducidad("2024-02-29");
        externalUCuencaID.setVigente(false);
        externalUCuencaID.setFirma("firma");

        // Configura el comportamiento esperado del mapeador en caso de querer simular
        //when(mapper.mapToUCuencaID(externalUCuencaID)).thenReturn(expectedUCuencaID);
        UCuencaIDMapperImpl mapper = new UCuencaIDMapperImpl();

        // Actuar
        UCuencaID actualUCuencaID = mapper.mapToUCuencaID(externalUCuencaID);

        // Afirmar
        assertNotNull(actualUCuencaID, "El resultado de mapToUCuencaID no debería ser null");
        assertEquals(externalUCuencaID.getCodigo(), actualUCuencaID.getCodigo(), "Los códigos mapeados no coincide con el esperado");
        assertEquals(externalUCuencaID.getIdentificacion(), actualUCuencaID.getIdentificacion(), "Las identifaciones mapeadas no coincide con el esperado");
        assertEquals(externalUCuencaID.getFechaEmision(), actualUCuencaID.getFechaEmision(), "Las fechas de emisión mapeadas no coincide con el esperado");
        assertEquals(externalUCuencaID.getFechaCaducidad(), actualUCuencaID.getFechaCaducidad(), "Las fechas de caducidad mapeadas no coincide con el esperado");
        assertEquals(externalUCuencaID.getVigente(), actualUCuencaID.getVigente(), "La vigentes mapeadas no coincide con el esperado");
        assertEquals(externalUCuencaID.getFirma(), actualUCuencaID.getFirma(), "Las firmas mapeadas no coincide con el esperado");
    }
}

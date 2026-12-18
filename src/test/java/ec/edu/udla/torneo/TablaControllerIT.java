package ec.edu.udla.torneo;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TablaControllerIT {
    @Autowired
    private TestRestTemplate cliente;

    @Test
    void respondeConElResumenEnJson() {
        var respuesta = cliente.getForEntity(
                "/api/puntos?victorias=2&empates=1&derrotas=1", JsonNode.class);

        assertEquals(HttpStatus.OK, respuesta.getStatusCode());
        assertEquals(MediaType.APPLICATION_JSON, respuesta.getHeaders().getContentType());
        var resumen = respuesta.getBody();
        assertNotNull(resumen);
        assertEquals(4, resumen.required("partidos").intValue());
        assertEquals(7, resumen.required("puntos").intValue());
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "victorias=-1&empates=1&derrotas=0",
        "victorias=2&empates=1",
        "victorias=2&empates=abc&derrotas=0"
    })
    void devuelve400SiLaPeticionEsInvalida(String consulta) {
        var respuesta = cliente.getForEntity("/api/puntos?" + consulta, String.class);
        assertEquals(HttpStatus.BAD_REQUEST, respuesta.getStatusCode());
    }
}

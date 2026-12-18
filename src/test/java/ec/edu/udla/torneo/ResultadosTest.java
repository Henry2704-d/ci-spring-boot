package ec.edu.udla.torneo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ResultadosTest {
    @ParameterizedTest
    @CsvSource({
        "0, 0, 0, 0, 0",
        "2, 0, 0, 2, 6",
        "0, 3, 0, 3, 3",
        "0, 0, 4, 4, 0",
        "2, 1, 1, 4, 7"
    })
    void calculaPartidosYPuntos(int victorias, int empates, int derrotas,
                                 long partidos, long puntos) {
        var resultados = new Resultados(victorias, empates, derrotas);
        assertEquals(partidos, resultados.partidos());
        assertEquals(puntos, resultados.puntos());
    }

    @ParameterizedTest
    @CsvSource({"-1, 0, 0", "0, -1, 0", "0, 0, -1"})
    void rechazaResultadosNegativos(int victorias, int empates, int derrotas) {
        assertThrows(IllegalArgumentException.class,
                () -> new Resultados(victorias, empates, derrotas));
    }

    @Test
    void evitaDesbordamientoAlSumarOMultiplicar() {
        var resultados = new Resultados(Integer.MAX_VALUE, 1, 1);
        assertEquals(2147483649L, resultados.partidos());
        assertEquals(6442450942L, resultados.puntos());
    }
}

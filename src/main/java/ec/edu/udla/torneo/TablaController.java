package ec.edu.udla.torneo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class TablaController {
    public record Resumen(long partidos, long puntos) {}

    @GetMapping("/api/puntos")
    public Resumen calcular(@RequestParam int victorias,
                            @RequestParam int empates,
                            @RequestParam int derrotas) {
        try {
            var resultados = new Resultados(victorias, empates, derrotas);
            return new Resumen(resultados.partidos(), resultados.puntos());
        } catch (IllegalArgumentException error) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, error.getMessage(), error);
        }
    }
}

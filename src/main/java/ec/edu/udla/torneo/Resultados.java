package ec.edu.udla.torneo;

public record Resultados(int victorias, int empates, int derrotas) {
    public Resultados {
        if (victorias < 0 || empates < 0 || derrotas < 0) {
            throw new IllegalArgumentException("Los resultados no pueden ser negativos");
        }
    }

    public long partidos() {
        return (long) victorias + empates + derrotas;
    }

    public long puntos() {
        return 3L * victorias + empates;
    }
}

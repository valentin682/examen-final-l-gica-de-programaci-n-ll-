package utilidades;

public class Cronometro {

    private long tiempoInicio;

    public void iniciar() {
        tiempoInicio = System.nanoTime();
    }

    public String obtenerTiempoFormateado() {
        long nanosegundos = System.nanoTime() - tiempoInicio;
        long milisegundosTotales = nanosegundos / 1_000_000;

        long horas = milisegundosTotales / 3_600_000;
        long minutos = (milisegundosTotales / 60_000) % 60;
        long segundos = (milisegundosTotales / 1_000) % 60;
        long milisegundos = milisegundosTotales % 1_000;

        return String.format("%02d:%02d:%02d.%03d", horas, minutos, segundos, milisegundos);
    }
}

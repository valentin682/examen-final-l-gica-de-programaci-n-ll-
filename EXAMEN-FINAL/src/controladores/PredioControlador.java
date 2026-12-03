package controladores;

import java.io.IOException;
import modelos.Predio;
import servicios.ArchivoPredioServicio;
import servicios.OrdenamientoBusquedaServicio;
import utilidades.Cronometro;
import vistas.PredioVista;

public class PredioControlador {

    private final PredioVista vista;
    private final ArchivoPredioServicio archivoServicio;
    private final OrdenamientoBusquedaServicio ordenamientoBusquedaServicio;
    private final Cronometro cronometro;
    private Predio[] predios;

    public PredioControlador(PredioVista vista, String rutaCsv) {
        this.vista = vista;
        this.archivoServicio = new ArchivoPredioServicio();
        this.ordenamientoBusquedaServicio = new OrdenamientoBusquedaServicio();
        this.cronometro = new Cronometro();

        registrarEventos();
        cargarDatosIniciales(rutaCsv);
    }

    private void registrarEventos() {
        vista.agregarListenerOrdenar(evt -> ejecutarOrdenamiento());
        vista.agregarListenerBuscar(evt -> ejecutarBusquedaBinaria());
    }

    private void cargarDatosIniciales(String rutaCsv) {
        try {
            cronometro.iniciar();
            predios = archivoServicio.cargarPredios(rutaCsv);
            String tiempoCarga = cronometro.obtenerTiempoFormateado();

            vista.mostrarPredios(predios);
            vista.setEstado("Registros cargados: " + predios.length + " (Tiempo de carga: " + tiempoCarga + ")");
        } catch (IOException ex) {
            vista.mostrarMensajeError("No se pudo leer el archivo predios.csv:\n" + ex.getMessage());
        }
    }

    private void ejecutarOrdenamiento() {
        if (predios == null || predios.length == 0) {
            return;
        }

        int columna = vista.getColumnaSeleccionada();

        cronometro.iniciar();
        ordenamientoBusquedaServicio.ordenarPorMezcla(predios, columna);
        String tiempo = cronometro.obtenerTiempoFormateado();

        vista.mostrarPredios(predios);
        vista.setTiempo(tiempo);
        vista.setEstado("Lista ordenada por Mezcla (" + predios.length + " registros).");
    }

    private void ejecutarBusquedaBinaria() {
        if (predios == null || predios.length == 0) {
            return;
        }

        String criterio = vista.getTextoBusqueda();
        if (criterio == null || criterio.trim().isEmpty()) {
            vista.seleccionarRangoFilas(-1, -1);
            vista.setEstado("Digite un criterio de búsqueda completo o parcial.");
            return;
        }

        int columna = vista.getColumnaSeleccionada();

        // Ordena primero por la columna elegida y luego ejecuta la búsqueda binaria
        cronometro.iniciar();
        ordenamientoBusquedaServicio.ordenarPorMezcla(predios, columna);
        int[] rangoCoincidencias = ordenamientoBusquedaServicio.buscarRangoBinario(predios, columna, criterio);
        String tiempoTotal = cronometro.obtenerTiempoFormateado();

        vista.mostrarPredios(predios);
        vista.setTiempo(tiempoTotal);

        int filaInicio = rangoCoincidencias[0];
        int filaFin = rangoCoincidencias[1];

        if (filaInicio == -1) {
            vista.seleccionarRangoFilas(-1, -1);
            vista.setEstado("No se encontraron registros que inicien con \"" + criterio.trim() + "\".");
        } else {
            int cantidadEncontrada = (filaFin - filaInicio) + 1;
            vista.seleccionarRangoFilas(filaInicio, filaFin);
            vista.setEstado("Coincidencias encontradas: " + cantidadEncontrada
                    + " (filas " + (filaInicio + 1) + " a " + (filaFin + 1) + ").");
        }
    }
}

package servicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import modelos.Predio;

public class ArchivoPredioServicio {

    private static final String SEPARADOR = ",";
    private static final int MINIMO_COLUMNAS = 4;

    public Predio[] cargarPredios(String rutaArchivo) throws IOException {
        List<Predio> listaPredios = new ArrayList<>(50_000);

        try (BufferedReader lector = Files.newBufferedReader(Paths.get(rutaArchivo), StandardCharsets.UTF_8)) {
            lector.readLine(); // Omitir fila de encabezado
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    Predio predio = parsearLinea(linea);
                    if (predio != null) {
                        listaPredios.add(predio);
                    }
                }
            }
        }

        return listaPredios.toArray(new Predio[0]);
    }

    private Predio parsearLinea(String linea) {
        String[] partes = linea.split(SEPARADOR, -1);
        if (partes.length < MINIMO_COLUMNAS) {
            return null;
        }

        String npn = partes[0].trim();
        String municipio = partes[1].trim();
        String ficha = partes[partes.length - 1].trim();
        String direccion = reconstruirDireccion(partes);

        return new Predio(npn, municipio, direccion, ficha);
    }

    private String reconstruirDireccion(String[] partes) {
        if (partes.length == MINIMO_COLUMNAS) {
            return partes[2].trim();
        }
        StringBuilder direccion = new StringBuilder();
        for (int i = 2; i < partes.length - 1; i++) {
            if (i > 2) {
                direccion.append(SEPARADOR);
            }
            direccion.append(partes[i]);
        }
        return direccion.toString().trim();
    }
}

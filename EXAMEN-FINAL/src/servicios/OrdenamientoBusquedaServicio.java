package servicios;

import modelos.Predio;

public class OrdenamientoBusquedaServicio {

    // ==================== ORDENAMIENTO POR MEZCLA (RECURSIVO) ====================
    public void ordenarPorMezcla(Predio[] predios, int columna) {
        if (predios == null || predios.length <= 1) {
            return;
        }
        Predio[] auxiliar = new Predio[predios.length];
        ordenarMezclaRecursivo(predios, auxiliar, 0, predios.length - 1, columna);
    }

    private void ordenarMezclaRecursivo(Predio[] predios, Predio[] auxiliar, int inicio, int fin, int columna) {
        if (inicio >= fin) {
            return;
        }
        int medio = inicio + (fin - inicio) / 2;
        ordenarMezclaRecursivo(predios, auxiliar, inicio, medio, columna);
        ordenarMezclaRecursivo(predios, auxiliar, medio + 1, fin, columna);
        mezclar(predios, auxiliar, inicio, medio, fin, columna);
    }

    private void mezclar(Predio[] predios, Predio[] auxiliar, int inicio, int medio, int fin, int columna) {
        int i = inicio;
        int j = medio + 1;
        int k = inicio;

        while (i <= medio && j <= fin) {
            String valorIzquierda = predios[i].obtenerValorNormalizado(columna);
            String valorDerecha = predios[j].obtenerValorNormalizado(columna);

            if (valorIzquierda.compareTo(valorDerecha) <= 0) {
                auxiliar[k++] = predios[i++];
            } else {
                auxiliar[k++] = predios[j++];
            }
        }

        while (i <= medio) {
            auxiliar[k++] = predios[i++];
        }

        while (j <= fin) {
            auxiliar[k++] = predios[j++];
        }

        for (int indice = inicio; indice <= fin; indice++) {
            predios[indice] = auxiliar[indice];
        }
    }

    // ==================== BÚSQUEDA BINARIA PARCIAL (RECURSIVA) ====================
    /**
     * Busca todas las filas cuyo valor en la columna indicada comience con el criterio dado.
     * Retorna [indiceInicio, indiceFin], o [-1, -1] si no existen coincidencias.
     */
    public int[] buscarRangoBinario(Predio[] predios, int columna, String criterio) {
        if (predios == null || predios.length == 0 || criterio == null || criterio.trim().isEmpty()) {
            return new int[]{-1, -1};
        }

        String prefijoBuscado = criterio.trim().toUpperCase();
        int indiceEncontrado = busquedaBinariaRecursiva(predios, columna, prefijoBuscado, 0, predios.length - 1);

        if (indiceEncontrado == -1) {
            return new int[]{-1, -1};
        }

        int inicio = expandirIzquierda(predios, columna, prefijoBuscado, indiceEncontrado);
        int fin = expandirDerecha(predios, columna, prefijoBuscado, indiceEncontrado);

        return new int[]{inicio, fin};
    }

    private int busquedaBinariaRecursiva(Predio[] predios, int columna, String prefijoBuscado, int inicio, int fin) {
        if (inicio > fin) {
            return -1;
        }

        int medio = inicio + (fin - inicio) / 2;
        String valorActual = predios[medio].obtenerValorNormalizado(columna);

        if (valorActual.startsWith(prefijoBuscado)) {
            return medio;
        }

        if (valorActual.compareTo(prefijoBuscado) < 0) {
            return busquedaBinariaRecursiva(predios, columna, prefijoBuscado, medio + 1, fin);
        } else {
            return busquedaBinariaRecursiva(predios, columna, prefijoBuscado, inicio, medio - 1);
        }
    }

    private int expandirIzquierda(Predio[] predios, int columna, String prefijoBuscado, int indice) {
        int actual = indice;
        while (actual > 0 && predios[actual - 1].obtenerValorNormalizado(columna).startsWith(prefijoBuscado)) {
            actual--;
        }
        return actual;
    }

    private int expandirDerecha(Predio[] predios, int columna, String prefijoBuscado, int indice) {
        int actual = indice;
        while (actual < predios.length - 1
                && predios[actual + 1].obtenerValorNormalizado(columna).startsWith(prefijoBuscado)) {
            actual++;
        }
        return actual;
    }
}

package modelos;

public class Predio {

    public static final int COLUMNA_NPN = 0;
    public static final int COLUMNA_MUNICIPIO = 1;
    public static final int COLUMNA_DIRECCION = 2;
    public static final int COLUMNA_FICHA = 3;

    private final String npn;
    private final String municipio;
    private final String direccion;
    private final String ficha;

    public Predio(String npn, String municipio, String direccion, String ficha) {
        this.npn = npn;
        this.municipio = municipio;
        this.direccion = direccion;
        this.ficha = ficha;
    }

    public String getNpn() {
        return npn;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getFicha() {
        return ficha;
    }

    public String obtenerValorColumna(int indiceColumna) {
        switch (indiceColumna) {
            case COLUMNA_NPN:
                return npn;
            case COLUMNA_MUNICIPIO:
                return municipio;
            case COLUMNA_DIRECCION:
                return direccion;
            case COLUMNA_FICHA:
                return ficha;
            default:
                throw new IllegalArgumentException("Columna no válida: " + indiceColumna);
        }
    }

    public String obtenerValorNormalizado(int indiceColumna) {
        return obtenerValorColumna(indiceColumna).toUpperCase();
    }
}

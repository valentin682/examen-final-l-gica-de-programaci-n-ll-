import controladores.PredioControlador;
import javax.swing.SwingUtilities;
import vistas.PredioVista;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String rutaCsv = System.getProperty("user.dir") + "/src/datos/predios.csv";
            PredioVista vista = new PredioVista();
            new PredioControlador(vista, rutaCsv);
            vista.setVisible(true);
        });
    }
}

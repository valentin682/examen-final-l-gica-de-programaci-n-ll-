package vistas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;
import modelos.Predio;

public class PredioVista extends JFrame {

    private static final String[] COLUMNAS_BUSQUEDA = {"NPN", "Municipio", "Dirección", "Ficha"};
    private static final String[] ENCABEZADOS_TABLA = {"#", "NPN", "Municipio", "Dirección", "Ficha"};

    private JComboBox<String> cmbColumna;
    private JTextField txtTiempo;
    private JTextField txtBusqueda;
    private JButton btnOrdenar;
    private JButton btnBuscar;
    private JTable tblPredios;
    private JLabel lblEstado;

    public PredioVista() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Ordenamiento Predios");
        setSize(940, 560);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));
    }

    private void inicializarComponentes() {
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(4, 6, 0, 6));

        cmbColumna = new JComboBox<>(COLUMNAS_BUSQUEDA);
        cmbColumna.setPreferredSize(new Dimension(130, 28));

        btnOrdenar = new JButton("Ordenar");
        btnOrdenar.setPreferredSize(new Dimension(95, 28));

        txtTiempo = new JTextField("00:00:00.000");
        txtTiempo.setPreferredSize(new Dimension(115, 28));
        txtTiempo.setEditable(false);
        txtTiempo.setHorizontalAlignment(JTextField.CENTER);
        txtTiempo.setFont(new Font("SansSerif", Font.BOLD, 12));

        txtBusqueda = new JTextField();
        txtBusqueda.setPreferredSize(new Dimension(180, 28));
        txtBusqueda.setToolTipText("Digite el criterio completo o parcial");

        btnBuscar = new JButton("Buscar");
        btnBuscar.setPreferredSize(new Dimension(95, 28));

        panelSuperior.add(new JLabel("Columna:"));
        panelSuperior.add(cmbColumna);
        panelSuperior.add(btnOrdenar);
        panelSuperior.add(new JLabel("Tiempo:"));
        panelSuperior.add(txtTiempo);
        panelSuperior.add(new JLabel("Buscar:"));
        panelSuperior.add(txtBusqueda);
        panelSuperior.add(btnBuscar);

        add(panelSuperior, BorderLayout.NORTH);

        tblPredios = new JTable();
        tblPredios.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        tblPredios.setRowHeight(22);
        tblPredios.setSelectionBackground(new Color(51, 153, 255));
        tblPredios.setSelectionForeground(Color.WHITE);

        JScrollPane scrollTabla = new JScrollPane(tblPredios);
        scrollTabla.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scrollTabla, BorderLayout.CENTER);

        lblEstado = new JLabel("Listo.");
        lblEstado.setBorder(BorderFactory.createEmptyBorder(4, 12, 8, 12));
        add(lblEstado, BorderLayout.SOUTH);
    }

    public void mostrarPredios(Predio[] predios) {
        int total = (predios == null) ? 0 : predios.length;
        Object[][] filas = new Object[total][ENCABEZADOS_TABLA.length];

        for (int i = 0; i < total; i++) {
            filas[i][0] = i + 1;
            filas[i][1] = predios[i].getNpn();
            filas[i][2] = predios[i].getMunicipio();
            filas[i][3] = predios[i].getDireccion();
            filas[i][4] = predios[i].getFicha();
        }

        DefaultTableModel modelo = new DefaultTableModel(filas, ENCABEZADOS_TABLA) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPredios.setModel(modelo);
        ajustarAnchoColumnas();
    }

    private void ajustarAnchoColumnas() {
        if (tblPredios.getColumnCount() == 5) {
            tblPredios.getColumnModel().getColumn(0).setPreferredWidth(55);
            tblPredios.getColumnModel().getColumn(1).setPreferredWidth(230);
            tblPredios.getColumnModel().getColumn(2).setPreferredWidth(130);
            tblPredios.getColumnModel().getColumn(3).setPreferredWidth(320);
            tblPredios.getColumnModel().getColumn(4).setPreferredWidth(110);
        }
    }

    public void seleccionarRangoFilas(int filaInicio, int filaFin) {
        if (filaInicio >= 0 && filaFin >= filaInicio && filaFin < tblPredios.getRowCount()) {
            tblPredios.setRowSelectionInterval(filaInicio, filaFin);
            Rectangle primeraCoincidencia = tblPredios.getCellRect(filaInicio, 0, true);
            tblPredios.scrollRectToVisible(primeraCoincidencia);
        } else {
            tblPredios.clearSelection();
        }
    }

    public int getColumnaSeleccionada() {
        return cmbColumna.getSelectedIndex();
    }

    public String getTextoBusqueda() {
        return txtBusqueda.getText();
    }

    public void setTiempo(String tiempo) {
        txtTiempo.setText(tiempo);
    }

    public void setEstado(String mensaje) {
        lblEstado.setText(mensaje);
    }

    public void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void agregarListenerOrdenar(ActionListener listener) {
        btnOrdenar.addActionListener(listener);
    }

    public void agregarListenerBuscar(ActionListener listener) {
        btnBuscar.addActionListener(listener);
        txtBusqueda.addActionListener(listener); // Permite ejecutar la búsqueda con Enter
    }
}

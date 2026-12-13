package sportlopez;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelReservas extends JPanel {

    private JComboBox<String> cmbSocio;
    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbDia;
    private JSpinner spnPlazas;
    private JLabel lblAforo;

    private JButton btnReservar;
    private JButton btnEliminar;

    private JTable tablaReservas;
    private DefaultTableModel modeloTabla;

    private String[] actividades = {"Boxeo","Spinning","Zumba","CrossFit","Entrenamiento funcional"};
    private int[] aforos = {18,24,22,16,14};

    public PanelReservas() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos de la reserva"));

        cmbSocio = new JComboBox<String>();
        cmbActividad = new JComboBox<String>(actividades);

        String[] dias = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
        cmbDia = new JComboBox<String>(dias);

        spnPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        lblAforo = new JLabel(aforos[0] + " plazas disponibles");

        panelFormulario.add(new JLabel("Socio:"));
        panelFormulario.add(cmbSocio);

        panelFormulario.add(new JLabel("Actividad:"));
        panelFormulario.add(cmbActividad);

        panelFormulario.add(new JLabel("Dia de la semana:"));
        panelFormulario.add(cmbDia);

        panelFormulario.add(new JLabel("Numero de plazas:"));
        panelFormulario.add(spnPlazas);

        panelFormulario.add(new JLabel("Aforo disponible:"));
        panelFormulario.add(lblAforo);

        JPanel panelBotones = new JPanel(new FlowLayout());

        btnReservar = new JButton("Reservar");
        btnEliminar = new JButton("Eliminar reserva");

        panelBotones.add(btnReservar);
        panelBotones.add(btnEliminar);

        JPanel panelSuperior = new JPanel(new BorderLayout());

        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        String[] columnas = {"Socio","Actividad","Dia","Plazas"};

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaReservas = new JTable(modeloTabla);
        tablaReservas.setRowHeight(25);
        tablaReservas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tablaReservas);
        scroll.setBorder(BorderFactory.createTitledBorder("Listado de reservas"));

        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }
}
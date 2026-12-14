package sportlopez;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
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
    private DefaultTableModel modeloSocios;

    private String[] actividades = {"Boxeo","Spinning","Zumba","CrossFit","Entrenamiento funcional"};
    private int[] aforos = {18,24,22,16,14};

    public PanelReservas(PanelSocios panelSocios) {
        modeloSocios = panelSocios.getModeloTabla();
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

        btnReservar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarReserva();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarReserva();
            }
        });

        cmbActividad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarAforo();
            }
        });

        cmbDia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarAforo();
            }
        });

        modeloSocios.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                actualizarReservasSocios(e);
                actualizarSocios();
                actualizarAforo();
            }
        });

        actualizarSocios();
        actualizarAforo();
    }

    private void actualizarSocios() {
        Object seleccionado = cmbSocio.getSelectedItem();
        cmbSocio.removeAllItems();

        for (int i = 0; i < modeloSocios.getRowCount(); i++) {
            String nombre = modeloSocios.getValueAt(i, 0).toString();
            String apellidos = modeloSocios.getValueAt(i, 1).toString();
            String telefono = modeloSocios.getValueAt(i, 2).toString();
            cmbSocio.addItem(nombre + " " + apellidos + " - " + telefono);
        }

        if (seleccionado != null) {
            for (int i = 0; i < cmbSocio.getItemCount(); i++) {
                if (seleccionado.equals(cmbSocio.getItemAt(i))) {
                    cmbSocio.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private int calcularPlazasDisponibles() {
        String actividad = cmbActividad.getSelectedItem().toString();
        String dia = cmbDia.getSelectedItem().toString();
        int ocupadas = 0;
        int aforoMaximo = aforos[cmbActividad.getSelectedIndex()];

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String actividadReserva = modeloTabla.getValueAt(i, 1).toString();
            String diaReserva = modeloTabla.getValueAt(i, 2).toString();
            if (actividad.equals(actividadReserva) && dia.equals(diaReserva)) {
                ocupadas += Integer.parseInt(modeloTabla.getValueAt(i, 3).toString());
            }
        }
        return aforoMaximo - ocupadas;
    }

    private void actualizarAforo() {
        int disponibles = calcularPlazasDisponibles();
        lblAforo.setText(disponibles + " plazas disponibles");
    }

    private void realizarReserva() {
        if (cmbSocio.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debes registrar un socio primero.");
            return;
        }

        try {
            spnPlazas.commitEdit();
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Introduce un numero de plazas valido.");
            return;
        }

        int plazas = (int) spnPlazas.getValue();
        if (plazas > calcularPlazasDisponibles()) {
            JOptionPane.showMessageDialog(this, "No hay suficientes plazas disponibles.");
            return;
        }

        Object[] reserva = {cmbSocio.getSelectedItem(),cmbActividad.getSelectedItem(),cmbDia.getSelectedItem(),plazas};
        modeloTabla.addRow(reserva);
        actualizarAforo();
        spnPlazas.setValue(1);
        JOptionPane.showMessageDialog(this, "Reserva realizada correctamente.");
    }

    private void eliminarReserva() {
        int fila = tablaReservas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona una reserva para eliminar.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar la reserva?", "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            modeloTabla.removeRow(fila);
            actualizarAforo();
        }
    }

    private void actualizarReservasSocios(TableModelEvent e) {
        int fila = e.getFirstRow();
        if (fila < 0 || fila >= cmbSocio.getItemCount()) {
            return;
        }

        String socioAnterior = cmbSocio.getItemAt(fila);
        if (e.getType() == TableModelEvent.DELETE) {
            for (int i = modeloTabla.getRowCount() - 1; i >= 0; i--) {
                if (socioAnterior.equals(modeloTabla.getValueAt(i, 0))) {
                    modeloTabla.removeRow(i);
                }
            }
        }

        if (e.getType() == TableModelEvent.UPDATE) {
            String nombre = modeloSocios.getValueAt(fila, 0).toString();
            String apellidos = modeloSocios.getValueAt(fila, 1).toString();
            String telefono = modeloSocios.getValueAt(fila, 2).toString();
            String socioNuevo = nombre + " " + apellidos + " - " + telefono;

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                if (socioAnterior.equals(modeloTabla.getValueAt(i, 0))) {
                    modeloTabla.setValueAt(socioNuevo, i, 0);
                }
            }
        }
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public String[] getActividades() {
        return actividades;
    }
    public int getAforoMaximo(int indice) {
        return aforos[indice];
    }
}
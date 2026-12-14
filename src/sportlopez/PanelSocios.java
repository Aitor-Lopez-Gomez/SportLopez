package sportlopez;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class PanelSocios extends JPanel {
    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JComboBox<String> cmbCuota;
    private JButton btnAlta;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;
    private JTable tablaSocios;
    private DefaultTableModel modeloTabla;

    public PanelSocios() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del socio"));
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();
        String[] cuotas = {"Mensual","Premium","Joven"};
        cmbCuota = new JComboBox<String>(cuotas);
        
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Apellidos:"));
        panelFormulario.add(txtApellidos);
        panelFormulario.add(new JLabel("Telefono:"));
        panelFormulario.add(txtTelefono);
        panelFormulario.add(new JLabel("Edad:"));
        panelFormulario.add(txtEdad);
        panelFormulario.add(new JLabel("Tipo de cuota:"));
        panelFormulario.add(cmbCuota);
        
        JPanel panelBotones = new JPanel(new FlowLayout());

        btnAlta = new JButton("Dar de alta");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnAlta);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout());

        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        String[] columnas = {"Nombre","Apellidos","Telefono","Edad","Cuota"};

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaSocios = new JTable(modeloTabla);
        tablaSocios.setRowHeight(25);
        tablaSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tablaSocios);
        scroll.setBorder(BorderFactory.createTitledBorder("Listado de socios"));

        add(panelSuperior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                altaSocio();
            }
        });

        btnModificar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarSocio();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarSocio();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });

        tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    cargarSocio();
                }
            }
        });
    }

    private void altaSocio() {

        if (!validarDatos(-1)) {
            return;
        }

        Object[] socio = {txtNombre.getText().trim(),txtApellidos.getText().trim(),txtTelefono.getText().trim(),txtEdad.getText().trim(),cmbCuota.getSelectedItem()};

        modeloTabla.addRow(socio);
        limpiarFormulario();
    }

    private void modificarSocio() {

        int fila = tablaSocios.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un socio para modificar.");
            return;
        }

        if (!validarDatos(fila)) {
            return;
        }

        modeloTabla.setValueAt(txtNombre.getText().trim(), fila, 0);
        modeloTabla.setValueAt(txtApellidos.getText().trim(), fila, 1);
        modeloTabla.setValueAt(txtTelefono.getText().trim(), fila, 2);
        modeloTabla.setValueAt(txtEdad.getText().trim(), fila, 3);
        modeloTabla.setValueAt(cmbCuota.getSelectedItem(), fila, 4);

        limpiarFormulario();
    }

    private void eliminarSocio() {

        int fila = tablaSocios.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un socio para eliminar.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar al socio y sus reservas?", "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            modeloTabla.removeRow(fila);
            limpiarFormulario();
        }
    }

    private void cargarSocio() {

        int fila = tablaSocios.getSelectedRow();

        if (fila != -1) {
            txtNombre.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtApellidos.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtEdad.setText(modeloTabla.getValueAt(fila, 3).toString());
            cmbCuota.setSelectedItem(modeloTabla.getValueAt(fila, 4));
        }
    }

    private void limpiarFormulario() {

        tablaSocios.clearSelection();

        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEdad.setText("");
        cmbCuota.setSelectedIndex(0);
    }

    private boolean validarDatos(int filaActual) {

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String edad = txtEdad.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() || edad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debes completar todos los campos.");
            return false;
        }

        if (!telefono.matches("[0-9]{9}")) {
            JOptionPane.showMessageDialog(this, "El telefono debe tener 9 digitos.");
            return false;
        }

        try {
            int edadNumerica = Integer.parseInt(edad);

            if (edadNumerica <= 0 || edadNumerica > 120) {
                JOptionPane.showMessageDialog(this, "Introduce una edad valida.");
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un numero entero.");
            return false;
        }

        for (int i = 0; i < modeloTabla.getRowCount(); i++) {

            if (i != filaActual) {

                String telefonoRegistrado = modeloTabla.getValueAt(i, 2).toString();

                if (telefono.equals(telefonoRegistrado)) {
                    JOptionPane.showMessageDialog(this, "Ya existe un socio con ese telefono.");
                    return false;
                }
            }
        }

        return true;
    }
    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
}
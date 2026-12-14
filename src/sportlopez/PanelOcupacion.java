package sportlopez;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;

public class PanelOcupacion extends JPanel {

    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbDia;
    private JLabel lblOcupacion;
    private JPanel panelBarra;
    private PanelReservas panelReservas;
    private DefaultTableModel modeloReservas;
    private int porcentaje = 0;
    private int objetivo = 0;
    private Timer timer;

    public PanelOcupacion(PanelReservas panelReservas) {
        this.panelReservas = panelReservas;
        modeloReservas = panelReservas.getModeloTabla();
        setLayout(new BorderLayout());

        JPanel panelOpciones = new JPanel(new GridLayout(4,1));
        cmbActividad = new JComboBox<String>(panelReservas.getActividades());
        String[] dias = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
        cmbDia = new JComboBox<String>(dias);

        panelOpciones.add(new JLabel("Actividad:"));
        panelOpciones.add(cmbActividad);
        panelOpciones.add(new JLabel("Dia:"));
        panelOpciones.add(cmbDia);

        JPanel panelLateral = new JPanel(new BorderLayout());
        panelLateral.add(panelOpciones,BorderLayout.NORTH);
        lblOcupacion = new JLabel("Ocupacion: 0%",SwingConstants.CENTER);

        panelBarra = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int ancho = 80;
                int alto = Math.min(300,Math.max(0,getHeight() - 60));
                int x = (getWidth() - ancho) / 2;
                int relleno = alto * porcentaje / 100;

                g.setColor(Color.WHITE);
                g.fillRect(x,30,ancho,alto);

                if (porcentaje < 50) {
                    g.setColor(Color.GREEN);
                } else if (porcentaje < 80) {
                    g.setColor(Color.YELLOW);
                } else {
                    g.setColor(Color.RED);
                }

                g.fillRect(x,30 + alto - relleno,ancho,relleno);
                g.setColor(Color.BLACK);
                g.drawRect(x,30,ancho,alto);
            }
        };

        add(panelLateral,BorderLayout.WEST);
        add(panelBarra,BorderLayout.CENTER);
        add(lblOcupacion,BorderLayout.SOUTH);

        timer = new Timer(15,new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (porcentaje < objetivo) {
                    porcentaje++;
                } else if (porcentaje > objetivo) {
                    porcentaje--;
                }

                lblOcupacion.setText("Ocupacion: " + porcentaje + "%");
                panelBarra.repaint();

                if (porcentaje == objetivo) {
                    timer.stop();
                }
            }
        });

        cmbActividad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarOcupacion();
            }
        });

        cmbDia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarOcupacion();
            }
        });

        modeloReservas.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                actualizarOcupacion();
            }
        });
        actualizarOcupacion();
    }

    private void actualizarOcupacion() {
        String actividad = cmbActividad.getSelectedItem().toString();
        String dia = cmbDia.getSelectedItem().toString();
        int aforo = panelReservas.getAforoMaximo(cmbActividad.getSelectedIndex());
        int ocupadas = 0;

        for (int i = 0; i < modeloReservas.getRowCount(); i++) {
            String actividadReserva = modeloReservas.getValueAt(i,1).toString();
            String diaReserva = modeloReservas.getValueAt(i,2).toString();
            if (actividad.equals(actividadReserva) && dia.equals(diaReserva)) {
                ocupadas += Integer.parseInt(modeloReservas.getValueAt(i,3).toString());
            }
        }
        objetivo = ocupadas * 100 / aforo;
        timer.start();
    }
}
package sportlopez;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;

public class PanelGraficas extends JPanel {

    private DefaultTableModel modeloReservas;
    private String[] actividades;

    public PanelGraficas(PanelReservas panelReservas) {
        modeloReservas = panelReservas.getModeloTabla();
        actividades = panelReservas.getActividades();
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder("Reservas por actividad"));

        modeloReservas.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        String[] nombres = actividades.clone();
        int[] cantidades = new int[nombres.length];

        for (int i = 0; i < modeloReservas.getRowCount(); i++) {
            String actividad = modeloReservas.getValueAt(i, 1).toString();
            for (int j = 0; j < nombres.length; j++) {
                if (actividad.equals(nombres[j])) {
                    cantidades[j]++;
                }
            }
        }

        for (int i = 0; i < cantidades.length - 1; i++) {
            for (int j = i + 1; j < cantidades.length; j++) {
                if (cantidades[j] > cantidades[i]) {
                    int auxiliar = cantidades[i];
                    cantidades[i] = cantidades[j];
                    cantidades[j] = auxiliar;
                    String nombreAuxiliar = nombres[i];
                    nombres[i] = nombres[j];
                    nombres[j] = nombreAuxiliar;
                }
            }
        }

        int maximo = 1;
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > maximo) {
                maximo = cantidades[i];
            }
        }

        int anchoMaximo = Math.max(0, getWidth() - 300);
        for (int i = 0; i < nombres.length; i++) {
            int y = 60 + i * 60;
            int ancho = cantidades[i] * anchoMaximo / maximo;
            g2.setColor(Color.BLACK);
            g2.drawString(nombres[i], 20, y + 20);
            g2.setColor(Color.BLUE);
            g2.fillRect(200, y, ancho, 30);
            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(cantidades[i]), 210 + ancho, y + 20);
        }
    }
}
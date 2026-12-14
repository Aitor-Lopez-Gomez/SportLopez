package sportlopez;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelGraficas extends JPanel {

    private DefaultTableModel modeloReservas;
    private String[] actividades;

    public PanelGraficas(PanelReservas panelReservas) {

        modeloReservas = panelReservas.getModeloTabla();
        actividades = panelReservas.getActividades();

        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder("Estadisticas de reservas"));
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

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 22));
        g2.drawString("Ranking de reservas por actividad", 30, 55);

        int maximo = 1;

        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > maximo) {
                maximo = cantidades[i];
            }
        }

        int inicioX = 220;
        int inicioY = 100;
        int alturaBarra = 40;
        int separacion = 75;
        int anchoMaximo = Math.max(0, getWidth() - 300);

        Color[] colores = {new Color(45,110,180),new Color(60,150,100),new Color(230,150,50),new Color(150,90,180),new Color(190,70,70)};

        g2.setFont(new Font("Arial", Font.PLAIN, 15));

        for (int i = 0; i < nombres.length; i++) {

            int y = inicioY + i * separacion;
            int ancho = cantidades[i] * anchoMaximo / maximo;

            g2.setColor(Color.BLACK);
            g2.drawString(nombres[i], 20, y + 25);

            g2.setColor(colores[i % colores.length]);
            g2.fillRect(inicioX, y, ancho, alturaBarra);

            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(cantidades[i]), inicioX + ancho + 10, y + 25);
        }
    }
}
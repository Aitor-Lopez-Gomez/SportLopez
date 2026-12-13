package sportlopez;

import java.awt.BorderLayout;
import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    private JTabbedPane pestanas;
    private JMenuBar barraMenu;
    private JMenu menuArchivo;
    private JMenuItem opcionSalir;

    public VentanaPrincipal() {

        setTitle("SPORTLOPEZ - Gestion deportiva");
        setSize(920, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());	

        barraMenu = new JMenuBar();
        menuArchivo = new JMenu("Archivo");
        opcionSalir = new JMenuItem("Salir");

        opcionSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(opcionSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);

        pestanas = new JTabbedPane();

        pestanas.addTab("Socios", new PanelSocios());
        pestanas.addTab("Actividades y reservas", new PanelReservas());
        pestanas.addTab("Graficas", new JPanel());
        pestanas.addTab("Ocupacion", new JPanel());

        add(pestanas, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}
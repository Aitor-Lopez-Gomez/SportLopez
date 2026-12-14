package sportlopez;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTabbedPane;

public class VentanaPrincipal extends JFrame {
    private JTabbedPane pestanas;
    private JMenuBar barraMenu;
    private JMenu menuArchivo;
    private JMenuItem opcionSalir;
    
    public VentanaPrincipal() {
        setTitle("SportLopez - Gestion deportiva");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        barraMenu = new JMenuBar();
        menuArchivo = new JMenu("Archivo");
        opcionSalir = new JMenuItem("Salir");
        opcionSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menuArchivo.add(opcionSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);
        pestanas = new JTabbedPane();
        PanelSocios panelSocios = new PanelSocios();
        PanelReservas panelReservas = new PanelReservas(panelSocios);
        pestanas.addTab("Socios", panelSocios);
        pestanas.addTab("Actividades y reservas", panelReservas);
        pestanas.addTab("Graficas", new PanelGraficas(panelReservas));
        pestanas.addTab("Ocupacion", new PanelOcupacion(panelReservas));
        add(pestanas, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}
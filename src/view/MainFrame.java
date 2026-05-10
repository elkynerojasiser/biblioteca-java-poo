package view;

import dao.ConexionDB;
import javax.swing.*;

public class MainFrame extends JFrame {
    private JMenuBar menuBar;

    public MainFrame() {
        setTitle("Sistema de Biblioteca Escolar");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        menuBar = new JMenuBar();

        JMenu menuPersonas = new JMenu("Personas");
        JMenuItem itemPersonas = new JMenuItem("Gestionar Personas");
        itemPersonas.addActionListener(e -> {
            PersonaView view = new PersonaView();
            view.setVisible(true);
            view.toFront();
        });
        menuPersonas.add(itemPersonas);

        JMenu menuLibros = new JMenu("Libros");
        JMenuItem itemLibros = new JMenuItem("Gestionar Libros");
        itemLibros.addActionListener(e -> {
            LibroView view = new LibroView();
            view.setVisible(true);
            view.toFront();
        });
        menuLibros.add(itemLibros);

        JMenu menuPrestamos = new JMenu("Prestamos");
        JMenuItem itemPrestamos = new JMenuItem("Gestionar Prestamos");
        itemPrestamos.addActionListener(e -> {
            PrestamoView view = new PrestamoView();
            view.setVisible(true);
            view.toFront();
        });
        menuPrestamos.add(itemPrestamos);

        JMenu menuSalir = new JMenu("Salir");
        JMenuItem itemSalir = new JMenuItem("Cerrar Sistema");
        itemSalir.addActionListener(e -> {
            ConexionDB.cerrarConexion();
            System.exit(0);
        });
        menuSalir.add(itemSalir);

        menuBar.add(menuPersonas);
        menuBar.add(menuLibros);
        menuBar.add(menuPrestamos);
        menuBar.add(menuSalir);

        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}

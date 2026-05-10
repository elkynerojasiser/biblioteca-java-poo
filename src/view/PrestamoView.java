package view;

import dao.LibroDAO;
import dao.PersonaDAO;
import dao.PrestamoDAO;
import model.Libro;
import model.Persona;
import model.Prestamo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class PrestamoView extends JFrame {
    private PersonaDAO personaDAO;
    private LibroDAO libroDAO;
    private PrestamoDAO prestamoDAO;
    private JTextField txtIsbn, txtIdPersona, txtFechaPrestamo;
    private JTable tablaPrestamos;
    private DefaultTableModel modeloTabla;

    public PrestamoView() {
        personaDAO = new PersonaDAO();
        libroDAO = new LibroDAO();
        prestamoDAO = new PrestamoDAO();
        setTitle("Gestion de Prestamos");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblIsbn = new JLabel("ISBN del Libro:");
        JLabel lblIdPersona = new JLabel("ID de Persona:");
        JLabel lblFecha = new JLabel("Fecha Prestamo (dd/mm/aaaa):");

        txtIsbn = new JTextField(20);
        txtIdPersona = new JTextField(20);
        txtFechaPrestamo = new JTextField(20);

        JButton btnPrestar = new JButton("Prestar");
        btnPrestar.addActionListener(e -> realizarPrestamo());

        JButton btnDevolver = new JButton("Devolver Seleccionado");
        btnDevolver.addActionListener(e -> devolverLibro());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnPrestar);
        panelBotones.add(btnDevolver);

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(lblIsbn, gbc);
        gbc.gridx = 1;
        panelForm.add(txtIsbn, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(lblIdPersona, gbc);
        gbc.gridx = 1;
        panelForm.add(txtIdPersona, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(lblFecha, gbc);
        gbc.gridx = 1;
        panelForm.add(txtFechaPrestamo, gbc);

        modeloTabla = new DefaultTableModel(
            new Object[]{"ISBN", "Titulo", "Persona", "ID", "Fecha Prestamo", "Fecha Devolucion"}, 0
        );
        tablaPrestamos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaPrestamos);

        setLayout(new BorderLayout());
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        cargarTabla();
    }

    private void realizarPrestamo() {
        String isbn = txtIsbn.getText().trim();
        String idPersona = txtIdPersona.getText().trim();
        String fecha = txtFechaPrestamo.getText().trim();

        if (isbn.isEmpty() || idPersona.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Libro libro = libroDAO.buscarPorIsbn(isbn);
        Persona persona = personaDAO.buscarPorId(idPersona);

        if (libro == null) {
            JOptionPane.showMessageDialog(this, "Libro no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (persona == null) {
            JOptionPane.showMessageDialog(this, "Persona no encontrada.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!libro.isDisponible()) {
            JOptionPane.showMessageDialog(this, "El libro no esta disponible.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        libroDAO.actualizarDisponibilidad(isbn, false);
        prestamoDAO.insertar(new Prestamo(libro, persona, fecha));
        JOptionPane.showMessageDialog(this, "Prestamo realizado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
        cargarTabla();
    }

    private void devolverLibro() {
        int fila = tablaPrestamos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un prestamo de la lista.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String isbn = (String) modeloTabla.getValueAt(fila, 0);
        String fechaDevolucion = JOptionPane.showInputDialog(this, "Ingrese fecha de devolucion (dd/mm/aaaa):");

        if (fechaDevolucion == null || fechaDevolucion.trim().isEmpty()) {
            return;
        }

        libroDAO.actualizarDisponibilidad(isbn, true);
        prestamoDAO.registrarDevolucion(isbn, fechaDevolucion.trim());
        JOptionPane.showMessageDialog(this, "Devolucion registrada.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        cargarTabla();
    }

    private void limpiarCampos() {
        txtIsbn.setText("");
        txtIdPersona.setText("");
        txtFechaPrestamo.setText("");
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        ArrayList<Prestamo> prestamos = prestamoDAO.listarActivos();
        for (Prestamo p : prestamos) {
            modeloTabla.addRow(new Object[]{
                p.getLibro().getIsbn(),
                p.getLibro().getTitulo(),
                p.getPersona().getNombre(),
                p.getPersona().getId(),
                p.getFechaPrestamo(),
                p.getFechaDevolucion() != null ? p.getFechaDevolucion() : "Pendiente"
            });
        }
    }
}

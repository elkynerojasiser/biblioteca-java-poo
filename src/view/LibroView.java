package view;

import dao.LibroDAO;
import model.Libro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class LibroView extends JFrame {
    private LibroDAO libroDAO;
    private JTextField txtIsbn, txtTitulo, txtAutor;
    private JTable tablaLibros;
    private DefaultTableModel modeloTabla;
    private JPopupMenu popupMenu;

    public LibroView() {
        libroDAO = new LibroDAO();
        setTitle("Gestion de Libros");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panelForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblIsbn = new JLabel("ISBN:");
        JLabel lblTitulo = new JLabel("Titulo:");
        JLabel lblAutor = new JLabel("Autor:");

        txtIsbn = new JTextField(20);
        txtTitulo = new JTextField(20);
        txtAutor = new JTextField(20);

        JButton btnRegistrar = new JButton("Registrar Libro");
        btnRegistrar.addActionListener(e -> registrarLibro());

        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(lblIsbn, gbc);
        gbc.gridx = 1;
        panelForm.add(txtIsbn, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(lblTitulo, gbc);
        gbc.gridx = 1;
        panelForm.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(lblAutor, gbc);
        gbc.gridx = 1;
        panelForm.add(txtAutor, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panelForm.add(btnRegistrar, gbc);

        modeloTabla = new DefaultTableModel(
            new Object[]{"ISBN", "Titulo", "Autor", "Estado"}, 0
        );
        tablaLibros = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaLibros);

        popupMenu = new JPopupMenu();
        JMenuItem itemEditar = new JMenuItem("Editar");
        JMenuItem itemEliminar = new JMenuItem("Eliminar");
        popupMenu.add(itemEditar);
        popupMenu.add(itemEliminar);

        itemEditar.addActionListener(e -> editarLibro());
        itemEliminar.addActionListener(e -> eliminarLibro());

        tablaLibros.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int row = tablaLibros.rowAtPoint(e.getPoint());
                tablaLibros.getSelectionModel().setSelectionInterval(row, row);
                if (e.isPopupTrigger()) {
                    popupMenu.show(tablaLibros, e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    int row = tablaLibros.rowAtPoint(e.getPoint());
                    tablaLibros.getSelectionModel().setSelectionInterval(row, row);
                    popupMenu.show(tablaLibros, e.getX(), e.getY());
                }
            }
        });

        setLayout(new BorderLayout());
        add(panelForm, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        cargarTabla();
    }

    private void registrarLibro() {
        String isbn = txtIsbn.getText().trim();
        String titulo = txtTitulo.getText().trim();
        String autor = txtAutor.getText().trim();

        if (isbn.isEmpty() || titulo.isEmpty() || autor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        libroDAO.insertar(new Libro(isbn, titulo, autor));
        JOptionPane.showMessageDialog(this, "Libro registrado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
        cargarTabla();
    }

    private void limpiarCampos() {
        txtIsbn.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        ArrayList<Libro> libros = libroDAO.listarTodos();
        for (Libro libro : libros) {
            String estado = libro.isDisponible() ? "Disponible" : "Prestado";
            modeloTabla.addRow(new Object[]{libro.getIsbn(), libro.getTitulo(), libro.getAutor(), estado});
        }
    }

    private void editarLibro() {
        int fila = tablaLibros.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un libro de la lista.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String isbn = (String) modeloTabla.getValueAt(fila, 0);
        String titulo = (String) modeloTabla.getValueAt(fila, 1);
        String autor = (String) modeloTabla.getValueAt(fila, 2);

        JDialog dialogo = new JDialog(this, "Editar Libro", true);
        dialogo.setSize(350, 250);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblIsbn = new JLabel("ISBN:");
        JTextField txtIsbn = new JTextField(isbn);
        txtIsbn.setEditable(false);

        JLabel lblTitulo = new JLabel("Titulo:");
        JTextField txtTitulo = new JTextField(titulo);

        JLabel lblAutor = new JLabel("Autor:");
        JTextField txtAutor = new JTextField(autor);

        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar");

        gbc.gridx = 0; gbc.gridy = 0;
        dialogo.add(lblIsbn, gbc);
        gbc.gridx = 1;
        dialogo.add(txtIsbn, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        dialogo.add(lblTitulo, gbc);
        gbc.gridx = 1;
        dialogo.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        dialogo.add(lblAutor, gbc);
        gbc.gridx = 1;
        dialogo.add(txtAutor, gbc);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        dialogo.add(panelBotones, gbc);

        btnCancelar.addActionListener(e -> dialogo.dispose());

        btnGuardar.addActionListener(e -> {
            String nuevoTitulo = txtTitulo.getText().trim();
            String nuevoAutor = txtAutor.getText().trim();

            if (nuevoTitulo.isEmpty() || nuevoAutor.isEmpty()) {
                JOptionPane.showMessageDialog(dialogo, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            libroDAO.actualizar(new Libro(isbn, nuevoTitulo, nuevoAutor));
            JOptionPane.showMessageDialog(dialogo, "Libro actualizado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            dialogo.dispose();
            cargarTabla();
        });

        dialogo.setVisible(true);
    }

    private void eliminarLibro() {
        int fila = tablaLibros.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un libro de la lista.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String isbn = (String) modeloTabla.getValueAt(fila, 0);
        String titulo = (String) modeloTabla.getValueAt(fila, 1);
        String estado = (String) modeloTabla.getValueAt(fila, 3);

        if (estado.equals("Prestado")) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar un libro que esta prestado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Esta seguro de eliminar el libro \"" + titulo + "\"?",
            "Confirmar eliminacion",
            JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            libroDAO.eliminar(isbn);
            JOptionPane.showMessageDialog(this, "Libro eliminado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla();
        }
    }
}

package view;

import dao.PersonaDAO;
import model.Estudiante;
import model.Docente;
import model.Persona;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class PersonaView extends JFrame {
    private PersonaDAO personaDAO;
    private JTabbedPane tabbedPane;
    private JPanel panelEstudiante, panelDocente;
    private JTextField txtIdEst, txtNombreEst, txtCurso;
    private JTextField txtIdDoc, txtNombreDoc, txtMateria;
    private JTable tablaPersonas;
    private DefaultTableModel modeloTabla;
    private JPopupMenu popupMenu;

    public PersonaView() {
        personaDAO = new PersonaDAO();
        setTitle("Gestion de Personas");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();

        panelEstudiante = crearPanelEstudiante();
        panelDocente = crearPanelDocente();

        tabbedPane.addTab("Registrar Estudiante", panelEstudiante);
        tabbedPane.addTab("Registrar Docente", panelDocente);

        modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Nombre", "Tipo", "Detalle"}, 0
        );
        tablaPersonas = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaPersonas);

        popupMenu = new JPopupMenu();
        JMenuItem itemEditar = new JMenuItem("Editar");
        JMenuItem itemEliminar = new JMenuItem("Eliminar");
        popupMenu.add(itemEditar);
        popupMenu.add(itemEliminar);

        itemEditar.addActionListener(e -> editarPersona());
        itemEliminar.addActionListener(e -> eliminarPersona());

        tablaPersonas.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int row = tablaPersonas.rowAtPoint(e.getPoint());
                tablaPersonas.getSelectionModel().setSelectionInterval(row, row);
                if (e.isPopupTrigger()) {
                    popupMenu.show(tablaPersonas, e.getX(), e.getY());
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    int row = tablaPersonas.rowAtPoint(e.getPoint());
                    tablaPersonas.getSelectionModel().setSelectionInterval(row, row);
                    popupMenu.show(tablaPersonas, e.getX(), e.getY());
                }
            }
        });

        setLayout(new BorderLayout());
        add(tabbedPane, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        cargarTabla();
    }

    private JPanel crearPanelEstudiante() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblCurso = new JLabel("Curso:");

        txtIdEst = new JTextField(20);
        txtNombreEst = new JTextField(20);
        txtCurso = new JTextField(20);

        JButton btnRegistrar = new JButton("Registrar Estudiante");
        btnRegistrar.addActionListener(e -> registrarEstudiante());

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblId, gbc);
        gbc.gridx = 1;
        panel.add(txtIdEst, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblNombre, gbc);
        gbc.gridx = 1;
        panel.add(txtNombreEst, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblCurso, gbc);
        gbc.gridx = 1;
        panel.add(txtCurso, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnRegistrar, gbc);

        return panel;
    }

    private JPanel crearPanelDocente() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblMateria = new JLabel("Materia:");

        txtIdDoc = new JTextField(20);
        txtNombreDoc = new JTextField(20);
        txtMateria = new JTextField(20);

        JButton btnRegistrar = new JButton("Registrar Docente");
        btnRegistrar.addActionListener(e -> registrarDocente());

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblId, gbc);
        gbc.gridx = 1;
        panel.add(txtIdDoc, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblNombre, gbc);
        gbc.gridx = 1;
        panel.add(txtNombreDoc, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblMateria, gbc);
        gbc.gridx = 1;
        panel.add(txtMateria, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(btnRegistrar, gbc);

        return panel;
    }

    private void registrarEstudiante() {
        String id = txtIdEst.getText().trim();
        String nombre = txtNombreEst.getText().trim();
        String curso = txtCurso.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || curso.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        personaDAO.insertarEstudiante(new Estudiante(id, nombre, curso));
        JOptionPane.showMessageDialog(this, "Estudiante registrado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposEstudiante();
        cargarTabla();
    }

    private void registrarDocente() {
        String id = txtIdDoc.getText().trim();
        String nombre = txtNombreDoc.getText().trim();
        String materia = txtMateria.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || materia.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        personaDAO.insertarDocente(new Docente(id, nombre, materia));
        JOptionPane.showMessageDialog(this, "Docente registrado exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        limpiarCamposDocente();
        cargarTabla();
    }

    private void limpiarCamposEstudiante() {
        txtIdEst.setText("");
        txtNombreEst.setText("");
        txtCurso.setText("");
    }

    private void limpiarCamposDocente() {
        txtIdDoc.setText("");
        txtNombreDoc.setText("");
        txtMateria.setText("");
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        ArrayList<Persona> personas = personaDAO.listarPersonas();
        for (Persona p : personas) {
            if (p instanceof Estudiante) {
                modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), "Estudiante", ((Estudiante) p).getCurso()});
            } else if (p instanceof Docente) {
                modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), "Docente", ((Docente) p).getMateria()});
            }
        }
    }

    private void editarPersona() {
        int fila = tablaPersonas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona de la lista.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) modeloTabla.getValueAt(fila, 0);
        String nombre = (String) modeloTabla.getValueAt(fila, 1);
        String tipo = (String) modeloTabla.getValueAt(fila, 2);
        String detalle = (String) modeloTabla.getValueAt(fila, 3);

        JDialog dialogo = new JDialog(this, "Editar Persona", true);
        dialogo.setSize(350, 250);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField(id);
        txtId.setEditable(false);

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField(nombre);

        JLabel lblDetalle = new JLabel(tipo.equals("Estudiante") ? "Curso:" : "Materia:");
        JTextField txtDetalle = new JTextField(detalle);

        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar");

        gbc.gridx = 0; gbc.gridy = 0;
        dialogo.add(lblId, gbc);
        gbc.gridx = 1;
        dialogo.add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        dialogo.add(lblNombre, gbc);
        gbc.gridx = 1;
        dialogo.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        dialogo.add(lblDetalle, gbc);
        gbc.gridx = 1;
        dialogo.add(txtDetalle, gbc);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        dialogo.add(panelBotones, gbc);

        btnCancelar.addActionListener(e -> dialogo.dispose());

        btnGuardar.addActionListener(e -> {
            String nuevoNombre = txtNombre.getText().trim();
            String nuevoDetalle = txtDetalle.getText().trim();

            if (nuevoNombre.isEmpty() || nuevoDetalle.isEmpty()) {
                JOptionPane.showMessageDialog(dialogo, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (tipo.equals("Estudiante")) {
                personaDAO.actualizarEstudiante(new Estudiante(id, nuevoNombre, nuevoDetalle));
            } else {
                personaDAO.actualizarDocente(new Docente(id, nuevoNombre, nuevoDetalle));
            }

            JOptionPane.showMessageDialog(dialogo, "Persona actualizada exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            dialogo.dispose();
            cargarTabla();
        });

        dialogo.setVisible(true);
    }

    private void eliminarPersona() {
        int fila = tablaPersonas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una persona de la lista.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) modeloTabla.getValueAt(fila, 0);
        String nombre = (String) modeloTabla.getValueAt(fila, 1);

        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Esta seguro de eliminar a " + nombre + "?",
            "Confirmar eliminacion",
            JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            personaDAO.eliminar(id);
            JOptionPane.showMessageDialog(this, "Persona eliminada exitosamente.", "Exito", JOptionPane.INFORMATION_MESSAGE);
            cargarTabla();
        }
    }
}

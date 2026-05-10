package dao;

import model.Libro;
import model.Persona;
import model.Prestamo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PrestamoDAO {
    private Connection conexion;
    private PersonaDAO personaDAO;
    private LibroDAO libroDAO;

    public PrestamoDAO() {
        this.conexion = ConexionDB.getConexion();
        this.personaDAO = new PersonaDAO();
        this.libroDAO = new LibroDAO();
    }

    public void insertar(Prestamo prestamo) {
        String sql = "INSERT INTO prestamos (libro_isbn, persona_id, fecha_prestamo, fecha_devolucion) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, prestamo.getLibro().getIsbn());
            stmt.setString(2, prestamo.getPersona().getId());
            stmt.setString(3, prestamo.getFechaPrestamo());
            stmt.setString(4, prestamo.getFechaDevolucion());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar prestamo: " + e.getMessage());
        }
    }

    public ArrayList<Prestamo> listarActivos() {
        ArrayList<Prestamo> prestamos = new ArrayList<>();
        String sql = "SELECT id, libro_isbn, persona_id, fecha_prestamo, fecha_devolucion FROM prestamos WHERE fecha_devolucion IS NULL";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String isbn = rs.getString("libro_isbn");
                String idPersona = rs.getString("persona_id");
                String fechaPrestamo = rs.getString("fecha_prestamo");

                Libro libro = libroDAO.buscarPorIsbn(isbn);
                Persona persona = personaDAO.buscarPorId(idPersona);

                if (libro != null && persona != null) {
                    prestamos.add(new Prestamo(libro, persona, fechaPrestamo));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar prestamos activos: " + e.getMessage());
        }
        return prestamos;
    }

    public Prestamo buscarActivoPorIsbn(String isbn) {
        String sql = "SELECT id, libro_isbn, persona_id, fecha_prestamo, fecha_devolucion FROM prestamos WHERE libro_isbn = ? AND fecha_devolucion IS NULL";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String isbnLibro = rs.getString("libro_isbn");
                    String idPersona = rs.getString("persona_id");
                    String fechaPrestamo = rs.getString("fecha_prestamo");

                    Libro libro = libroDAO.buscarPorIsbn(isbnLibro);
                    Persona persona = personaDAO.buscarPorId(idPersona);

                    if (libro != null && persona != null) {
                        return new Prestamo(libro, persona, fechaPrestamo);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar prestamo activo: " + e.getMessage());
        }
        return null;
    }

    public void registrarDevolucion(String isbn, String fechaDevolucion) {
        String sql = "UPDATE prestamos SET fecha_devolucion = ? WHERE libro_isbn = ? AND fecha_devolucion IS NULL";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, fechaDevolucion);
            stmt.setString(2, isbn);
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Devolucion registrada en base de datos.");
            } else {
                System.out.println("No se encontro un prestamo activo para este libro.");
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar devolucion: " + e.getMessage());
        }
    }
}

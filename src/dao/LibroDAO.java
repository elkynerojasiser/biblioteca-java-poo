package dao;

import model.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LibroDAO {
    private Connection conexion;

    public LibroDAO() {
        this.conexion = ConexionDB.getConexion();
    }

    public void insertar(Libro libro) {
        String sql = "INSERT INTO libros (isbn, titulo, autor, disponible) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, libro.getIsbn());
            stmt.setString(2, libro.getTitulo());
            stmt.setString(3, libro.getAutor());
            stmt.setBoolean(4, libro.isDisponible());
            stmt.executeUpdate();
            System.out.println("Libro insertado exitosamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar libro: " + e.getMessage());
        }
    }

    public ArrayList<Libro> listarTodos() {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT isbn, titulo, autor, disponible FROM libros";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                libros.add(new Libro(
                    rs.getString("isbn"),
                    rs.getString("titulo"),
                    rs.getString("autor")
                ));
                libros.get(libros.size() - 1).setDisponible(rs.getBoolean("disponible"));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }
        return libros;
    }

    public ArrayList<Libro> listarDisponibles() {
        ArrayList<Libro> libros = new ArrayList<>();
        String sql = "SELECT isbn, titulo, autor, disponible FROM libros WHERE disponible = TRUE";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                libros.add(new Libro(
                    rs.getString("isbn"),
                    rs.getString("titulo"),
                    rs.getString("autor")
                ));
                libros.get(libros.size() - 1).setDisponible(true);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar libros disponibles: " + e.getMessage());
        }
        return libros;
    }

    public Libro buscarPorIsbn(String isbn) {
        String sql = "SELECT isbn, titulo, autor, disponible FROM libros WHERE isbn = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Libro(
                        rs.getString("isbn"),
                        rs.getString("titulo"),
                        rs.getString("autor")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar libro: " + e.getMessage());
        }
        return null;
    }

    public void actualizarDisponibilidad(String isbn, boolean disponible) {
        String sql = "UPDATE libros SET disponible = ? WHERE isbn = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setBoolean(1, disponible);
            stmt.setString(2, isbn);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar disponibilidad: " + e.getMessage());
        }
    }

    public void actualizar(Libro libro) {
        String sql = "UPDATE libros SET titulo = ?, autor = ? WHERE isbn = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getIsbn());
            stmt.executeUpdate();
            System.out.println("Libro actualizado exitosamente.");
        } catch (SQLException e) {
            System.out.println("Error al actualizar libro: " + e.getMessage());
        }
    }

    public void eliminar(String isbn) {
        String sql = "DELETE FROM libros WHERE isbn = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            stmt.executeUpdate();
            System.out.println("Libro eliminado exitosamente.");
        } catch (SQLException e) {
            System.out.println("Error al eliminar libro: " + e.getMessage());
        }
    }
}

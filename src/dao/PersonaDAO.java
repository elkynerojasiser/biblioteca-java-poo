package dao;

import model.Docente;
import model.Estudiante;
import model.Persona;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PersonaDAO {
    private Connection conexion;

    public PersonaDAO() {
        this.conexion = ConexionDB.getConexion();
    }

    public void insertarEstudiante(Estudiante estudiante) {
        String sqlPersona = "INSERT INTO personas (id, nombre) VALUES (?, ?)";
        String sqlEstudiante = "INSERT INTO estudiantes (id, curso) VALUES (?, ?)";

        try {
            conexion.setAutoCommit(false);
            try (PreparedStatement stmt1 = conexion.prepareStatement(sqlPersona);
                 PreparedStatement stmt2 = conexion.prepareStatement(sqlEstudiante)) {

                stmt1.setString(1, estudiante.getId());
                stmt1.setString(2, estudiante.getNombre());
                stmt1.executeUpdate();

                stmt2.setString(1, estudiante.getId());
                stmt2.setString(2, estudiante.getCurso());
                stmt2.executeUpdate();

                conexion.commit();
            }
        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error al insertar estudiante: " + e.getMessage());
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al restaurar auto-commit: " + e.getMessage());
            }
        }
    }

    public void insertarDocente(Docente docente) {
        String sqlPersona = "INSERT INTO personas (id, nombre) VALUES (?, ?)";
        String sqlDocente = "INSERT INTO docentes (id, materia) VALUES (?, ?)";

        try {
            conexion.setAutoCommit(false);
            try (PreparedStatement stmt1 = conexion.prepareStatement(sqlPersona);
                 PreparedStatement stmt2 = conexion.prepareStatement(sqlDocente)) {

                stmt1.setString(1, docente.getId());
                stmt1.setString(2, docente.getNombre());
                stmt1.executeUpdate();

                stmt2.setString(1, docente.getId());
                stmt2.setString(2, docente.getMateria());
                stmt2.executeUpdate();

                conexion.commit();
            }
        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error al insertar docente: " + e.getMessage());
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al restaurar auto-commit: " + e.getMessage());
            }
        }
    }

    public ArrayList<Persona> listarPersonas() {
        ArrayList<Persona> personas = new ArrayList<>();
        String sql = "SELECT p.id, p.nombre, e.curso, d.materia " +
                     "FROM personas p " +
                     "LEFT JOIN estudiantes e ON p.id = e.id " +
                     "LEFT JOIN docentes d ON p.id = d.id";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String id = rs.getString("id");
                String nombre = rs.getString("nombre");
                String curso = rs.getString("curso");
                String materia = rs.getString("materia");

                if (curso != null) {
                    personas.add(new Estudiante(id, nombre, curso));
                } else if (materia != null) {
                    personas.add(new Docente(id, nombre, materia));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar personas: " + e.getMessage());
        }
        return personas;
    }

    public Persona buscarPorId(String id) {
        String sqlEstudiante = "SELECT p.id, p.nombre, e.curso FROM personas p JOIN estudiantes e ON p.id = e.id WHERE p.id = ?";
        String sqlDocente = "SELECT p.id, p.nombre, d.materia FROM personas p JOIN docentes d ON p.id = d.id WHERE p.id = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sqlEstudiante)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Estudiante(rs.getString("id"), rs.getString("nombre"), rs.getString("curso"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar estudiante: " + e.getMessage());
        }

        try (PreparedStatement stmt = conexion.prepareStatement(sqlDocente)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Docente(rs.getString("id"), rs.getString("nombre"), rs.getString("materia"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar docente: " + e.getMessage());
        }

        return null;
    }

    public void actualizarEstudiante(Estudiante estudiante) {
        String sqlPersona = "UPDATE personas SET nombre = ? WHERE id = ?";
        String sqlEstudiante = "UPDATE estudiantes SET curso = ? WHERE id = ?";

        try {
            conexion.setAutoCommit(false);
            try (PreparedStatement stmt1 = conexion.prepareStatement(sqlPersona);
                 PreparedStatement stmt2 = conexion.prepareStatement(sqlEstudiante)) {

                stmt1.setString(1, estudiante.getNombre());
                stmt1.setString(2, estudiante.getId());
                stmt1.executeUpdate();

                stmt2.setString(1, estudiante.getCurso());
                stmt2.setString(2, estudiante.getId());
                stmt2.executeUpdate();

                conexion.commit();
            }
        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error al actualizar estudiante: " + e.getMessage());
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al restaurar auto-commit: " + e.getMessage());
            }
        }
    }

    public void actualizarDocente(Docente docente) {
        String sqlPersona = "UPDATE personas SET nombre = ? WHERE id = ?";
        String sqlDocente = "UPDATE docentes SET materia = ? WHERE id = ?";

        try {
            conexion.setAutoCommit(false);
            try (PreparedStatement stmt1 = conexion.prepareStatement(sqlPersona);
                 PreparedStatement stmt2 = conexion.prepareStatement(sqlDocente)) {

                stmt1.setString(1, docente.getNombre());
                stmt1.setString(2, docente.getId());
                stmt1.executeUpdate();

                stmt2.setString(1, docente.getMateria());
                stmt2.setString(2, docente.getId());
                stmt2.executeUpdate();

                conexion.commit();
            }
        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error al actualizar docente: " + e.getMessage());
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al restaurar auto-commit: " + e.getMessage());
            }
        }
    }

    public void eliminar(String id) {
        String sqlEstudiante = "DELETE FROM estudiantes WHERE id = ?";
        String sqlDocente = "DELETE FROM docentes WHERE id = ?";
        String sqlPersona = "DELETE FROM personas WHERE id = ?";

        try {
            conexion.setAutoCommit(false);

            try (PreparedStatement stmtEst = conexion.prepareStatement(sqlEstudiante)) {
                stmtEst.setString(1, id);
                stmtEst.executeUpdate();
            }

            try (PreparedStatement stmtDoc = conexion.prepareStatement(sqlDocente)) {
                stmtDoc.setString(1, id);
                stmtDoc.executeUpdate();
            }

            try (PreparedStatement stmtPer = conexion.prepareStatement(sqlPersona)) {
                stmtPer.setString(1, id);
                stmtPer.executeUpdate();
            }

            conexion.commit();
        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
            System.out.println("Error al eliminar persona: " + e.getMessage());
        } finally {
            try {
                conexion.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al restaurar auto-commit: " + e.getMessage());
            }
        }
    }
}

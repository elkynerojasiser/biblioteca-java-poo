package dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {
    private static Connection conexion = null;

    public static Connection getConexion() {
        if (conexion == null) {
            try {
                Properties props = new Properties();
                InputStream is = ConexionDB.class.getClassLoader().getResourceAsStream("config.properties");
                if (is == null) {
                    System.out.println("No se encontro config.properties en el classpath.");
                    return null;
                }
                props.load(is);
                is.close();

                String host = props.getProperty("db.host");
                String puerto = props.getProperty("db.puerto");
                String nombre = props.getProperty("db.nombre");
                String usuario = props.getProperty("db.usuario");
                String contrasena = props.getProperty("db.contrasena");

                String url = "jdbc:postgresql://" + host + ":" + puerto + "/" + nombre;
                conexion = DriverManager.getConnection(url, usuario, contrasena);
                System.out.println("Conexion establecida exitosamente.");
            } catch (IOException | SQLException e) {
                System.out.println("Error al conectar con la base de datos: " + e.getMessage());
            }
        }
        return conexion;
    }

    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
                System.out.println("Conexion cerrada.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar la conexion: " + e.getMessage());
            }
        }
    }
}

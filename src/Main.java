import service.Biblioteca;
import dao.ConexionDB;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Biblioteca biblioteca = new Biblioteca(scanner);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine();
            procesarOpcion(opcion);
        } while (opcion != 0);
        System.out.println("Gracias por usar el sistema. Hasta pronto!");
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE BIBLIOTECA ESCOLAR ===");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Registrar Docente");
        System.out.println("3. Registrar Libro");
        System.out.println("4. Prestar Libro");
        System.out.println("5. Devolver Libro");
        System.out.println("6. Listar Libros Disponibles");
        System.out.println("7. Listar Todos los Libros");
        System.out.println("8. Listar Prestamos Activos");
        System.out.println("9. Listar Personas");
        System.out.println("0. Salir");
        System.out.print("Seleccione opcion: ");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                biblioteca.registrarEstudiante();
                break;
            case 2:
                biblioteca.registrarDocente();
                break;
            case 3:
                biblioteca.registrarLibro();
                break;
            case 4:
                biblioteca.prestarLibro();
                break;
            case 5:
                biblioteca.devolverLibro();
                break;
            case 6:
                biblioteca.listarLibrosDisponibles();
                break;
            case 7:
                biblioteca.listarTodosLosLibros();
                break;
            case 8:
                biblioteca.listarPrestamosActivos();
                break;
            case 9:
                biblioteca.listarPersonas();
                break;
            case 0:
                ConexionDB.cerrarConexion();
                break;
            default:
                System.out.println("Opcion invalida.");
        }
    }
}

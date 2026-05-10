package service;

import dao.LibroDAO;
import dao.PersonaDAO;
import dao.PrestamoDAO;
import model.Libro;
import model.Persona;
import model.Prestamo;
import java.util.Scanner;

public class Biblioteca {
    private PersonaDAO personaDAO;
    private LibroDAO libroDAO;
    private PrestamoDAO prestamoDAO;
    private Scanner scanner;

    public Biblioteca(Scanner scanner) {
        this.personaDAO = new PersonaDAO();
        this.libroDAO = new LibroDAO();
        this.prestamoDAO = new PrestamoDAO();
        this.scanner = scanner;
    }

    public void registrarEstudiante() {
        System.out.print("Ingrese ID: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese curso: ");
        String curso = scanner.nextLine();
        personaDAO.insertarEstudiante(new model.Estudiante(id, nombre, curso));
        System.out.println("Estudiante registrado exitosamente.");
    }

    public void registrarDocente() {
        System.out.print("Ingrese ID: ");
        String id = scanner.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ingrese materia: ");
        String materia = scanner.nextLine();
        personaDAO.insertarDocente(new model.Docente(id, nombre, materia));
        System.out.println("Docente registrado exitosamente.");
    }

    public void registrarLibro() {
        System.out.print("Ingrese ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Ingrese titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Ingrese autor: ");
        String autor = scanner.nextLine();
        libroDAO.insertar(new model.Libro(isbn, titulo, autor));
        System.out.println("Libro registrado exitosamente.");
    }

    public void prestarLibro() {
        System.out.print("Ingrese ISBN del libro: ");
        String isbn = scanner.nextLine();
        System.out.print("Ingrese ID de la persona: ");
        String idPersona = scanner.nextLine();
        System.out.print("Ingrese fecha de prestamo (dd/mm/aaaa): ");
        String fecha = scanner.nextLine();

        Libro libro = libroDAO.buscarPorIsbn(isbn);
        Persona persona = personaDAO.buscarPorId(idPersona);

        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }
        if (persona == null) {
            System.out.println("Persona no encontrada.");
            return;
        }
        if (!libro.isDisponible()) {
            System.out.println("El libro no esta disponible.");
            return;
        }

        libroDAO.actualizarDisponibilidad(isbn, false);
        prestamoDAO.insertar(new model.Prestamo(libro, persona, fecha));
        System.out.println("Prestamo realizado exitosamente.");
    }

    public void devolverLibro() {
        System.out.print("Ingrese ISBN del libro: ");
        String isbn = scanner.nextLine();
        System.out.print("Ingrese fecha de devolucion (dd/mm/aaaa): ");
        String fecha = scanner.nextLine();

        Prestamo prestamo = prestamoDAO.buscarActivoPorIsbn(isbn);
        if (prestamo != null) {
            libroDAO.actualizarDisponibilidad(isbn, true);
            prestamoDAO.registrarDevolucion(isbn, fecha);
            System.out.println("Devolucion registrada exitosamente.");
        } else {
            System.out.println("No se encontro un prestamo activo para este libro.");
        }
    }

    public void listarLibrosDisponibles() {
        System.out.println("\n=== LIBROS DISPONIBLES ===");
        for (Libro libro : libroDAO.listarDisponibles()) {
            System.out.println(libro);
        }
    }

    public void listarTodosLosLibros() {
        System.out.println("\n=== TODOS LOS LIBROS ===");
        for (Libro libro : libroDAO.listarTodos()) {
            System.out.println(libro);
        }
    }

    public void listarPrestamosActivos() {
        System.out.println("\n=== PRESTAMOS ACTIVOS ===");
        for (Prestamo p : prestamoDAO.listarActivos()) {
            System.out.println(p);
        }
    }

    public void listarPersonas() {
        System.out.println("\n=== PERSONAS REGISTRADAS ===");
        for (Persona persona : personaDAO.listarPersonas()) {
            System.out.println(persona);
        }
    }
}

package model;

public class Prestamo {
    private Libro libro;
    private Persona persona;
    private String fechaPrestamo;
    private String fechaDevolucion;

    public Prestamo(Libro libro, Persona persona, String fechaPrestamo) {
        this.libro = libro;
        this.persona = persona;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null;
    }

    public Libro getLibro() {
        return libro;
    }

    public Persona getPersona() {
        return persona;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override
    public String toString() {
        String devolucion = fechaDevolucion != null ? fechaDevolucion : "Pendiente";
        return "Libro: " + libro.getTitulo() + " (ISBN: " + libro.getIsbn() + ") | Persona: " + persona.getNombre() + " (ID: " + persona.getId() + ") | Prestado: " + fechaPrestamo + " | Devolucion: " + devolucion;
    }
}

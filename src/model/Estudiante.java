package model;

public class Estudiante extends Persona {
    private String curso;

    public Estudiante(String id, String nombre, String curso) {
        super(id, nombre);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return super.toString() + " | Curso: " + curso + " (Estudiante)";
    }
}

package model;

public class Docente extends Persona {
    private String materia;

    public Docente(String id, String nombre, String materia) {
        super(id, nombre);
        this.materia = materia;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    @Override
    public String toString() {
        return super.toString() + " | Materia: " + materia + " (Docente)";
    }
}

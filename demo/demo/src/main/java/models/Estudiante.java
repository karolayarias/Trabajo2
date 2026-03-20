package models;

import java.util.List;

public class Estudiante {
    private String nombre;
    private int edad;
    private List<Curso> cursos;

    public Estudiante(String nombre, int edad, List<Curso> cursos) {
        this.nombre = nombre;
        this.edad = edad;
        this.cursos = cursos;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public List<Curso> getCursos() { return cursos; }
}

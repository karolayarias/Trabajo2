package repositories;

import models.*;
        import java.util.*;

public class EstudianteRepository {

    public static List<Estudiante> getEstudiantes() {

        List<Estudiante> lista = new ArrayList<>();

        lista.add(new Estudiante("Ana", 20, Arrays.asList(
                new Curso("Java", 30),
                new Curso("Python", 40)
        )));

        lista.add(new Estudiante("Luis", 22, Arrays.asList(
                new Curso("JavaScript", 25)
        )));

        lista.add(new Estudiante("Maria", 19, new ArrayList<>()));

        // agrega hasta 20 estudiantes
        for (int i = 0; i < 17; i++) {
            lista.add(new Estudiante("Estudiante" + i, 18 + i, new ArrayList<>()));
        }

        return lista;
    }
}
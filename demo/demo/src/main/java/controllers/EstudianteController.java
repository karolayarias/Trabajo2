package controllers;

import models.*;
import repositories.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.stream.*;

@Controller
public class EstudianteController {

    List<Estudiante> estudiantes = EstudianteRepository.getEstudiantes();

    @GetMapping("/punto1")
    public String punto1(Model model) {

        String nombres = estudiantes.stream()
                .map(e -> e.getNombre())
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", nombres);
        return "punto1";
    }


    @GetMapping("/punto2")
    public String punto2(Model model) {

        IntSummaryStatistics stats = estudiantes.stream()
                .flatMap(e -> e.getCursos().stream())
                .mapToInt(c -> c.getDuracion())
                .summaryStatistics();

        model.addAttribute("stats", stats);
        return "punto2";
    }


    @GetMapping("/punto3")
    public String punto3(Model model) {

        List<String> cursos = estudiantes.stream()
                .flatMap(e -> e.getCursos().stream())
                .map(c -> c.getNombre())
                .collect(Collectors.toList());

        model.addAttribute("lista", cursos);
        return "punto3";
    }


    @GetMapping("/punto4")
    public String punto4(Model model) {

        boolean sinCursos = estudiantes.stream()
                .anyMatch(e -> e.getCursos().isEmpty());

        boolean masDeUno = estudiantes.stream()
                .anyMatch(e -> e.getCursos().size() > 1);

        boolean ningunoMasDeTres = estudiantes.stream()
                .noneMatch(e -> e.getCursos().size() > 3);

        model.addAttribute("sinCursos", sinCursos);
        model.addAttribute("masDeUno", masDeUno);
        model.addAttribute("ningunoMasDeTres", ningunoMasDeTres);

        return "punto4";
    }

    @GetMapping("/punto5")
    public String punto5(Model model) {

        Optional<Curso> curso = estudiantes.stream()
                .flatMap(e -> e.getCursos().stream())
                .max(Comparator.comparing(Curso::getDuracion));

        model.addAttribute("curso", curso.orElse(null));
        return "punto5";
    }
}
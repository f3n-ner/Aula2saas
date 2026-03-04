package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ControleAlunosController {

    private Map<Integer, String> cursos = new HashMap<>();
    private Map<String, String> estudantes = new HashMap<>();

    public ControleAlunosController() {

        cursos.put(1, "Engenharia de Software");
        cursos.put(2, "Ciência da Computação");
        cursos.put(3, "Sistemas de Informação");
        cursos.put(4, "Análise e Desenvolvimento de Sistemas");
        cursos.put(5, "Engenharia da Computação");

        estudantes.put("2024001", "Matrícula: 2024001 | Nome: Enzo Fenner | Curso: Engenharia de Software | Semestre: 3");
        estudantes.put("2024002", "Matrícula: 2024002 | Nome: Vittorio Allevi Ueckert | Curso: Ciência da Computação | Semestre: 2");
        estudantes.put("2024003", "Matrícula: 2024003 | Nome: Fetos Beargrills | Curso: Sistemas de Informação | Semestre: 4");
    }

    @GetMapping("/sistema/info")
    public String sistemaInfo() {
        return "Sistema de Estudantes\n" +
                "Versão: 1.0\n" +
                "Data/Hora: " + LocalDateTime.now() + "\n" +
                "Status: funfando";
    }

    @GetMapping("/cursos")
    public Collection<String> listarCursos() {
        return cursos.values();
    }

    @GetMapping("/cursos/{id}")
    public String buscarCurso(@PathVariable int id) {
        return cursos.getOrDefault(id, "Curso não encontrado");
    }

    @GetMapping("/estudantes/{matricula}")
    public String buscarEstudante(@PathVariable String matricula) {
        return estudantes.getOrDefault(matricula, "Estudante não encontrado");
    }

    @GetMapping("/estudantes/curso/{nomeCurso}")
    public List<String> buscarPorCurso(@PathVariable String nomeCurso) {
        List<String> resultado = new ArrayList<>();

        for (String estudante : estudantes.values()) {
            if (estudante.toLowerCase().contains(nomeCurso.toLowerCase())) {
                resultado.add(estudante);
            }
        }

        return resultado;
    }
}
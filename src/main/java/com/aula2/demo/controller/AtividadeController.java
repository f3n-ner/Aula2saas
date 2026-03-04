package com.aula2.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class AtividadeController {

    @GetMapping("/saudacao/{nome}")
    public String saudacao(@PathVariable String nome) {
        return "Olá, " + nome + "! Bem-vindo(a) ao Spring Boot!";
    }


    @GetMapping("/soma/{n1}/{n2}")
    public int soma(@PathVariable int n1, @PathVariable int n2) {
        return n1 + n2;
    }


    @GetMapping("/info")
    public String info() {
        return "Sistema Aula 2\n" +
                "Java: " + System.getProperty("java.version") + "\n" +
                "Data/Hora: " + LocalDateTime.now() + "\n" +
                "Status: Aplicação top top!";
    }


    @GetMapping("/conversortemperatura/{celsius}")
    public String conversortemperatura(@PathVariable double celsius) {
        double fahrenheit = (celsius * 9/5) + 32;
        return celsius + "°C é Igual a " + fahrenheit + "°F";
    }
}
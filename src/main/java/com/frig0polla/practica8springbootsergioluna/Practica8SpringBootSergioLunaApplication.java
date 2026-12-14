package com.frig0polla.practica8springbootsergioluna;

import com.frig0polla.practica8springbootsergioluna.repositories.Consultas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class Practica8SpringBootSergioLunaApplication implements CommandLineRunner {


    private final Consultas consultas;

    public Practica8SpringBootSergioLunaApplication(Consultas consultas) {
        this.consultas = consultas;
    }

    @Override
    public void run(String... args) {
        mostrar("Consulta 1", consultas.consulta1());
        mostrar("Consulta 2", consultas.consulta2());
        mostrar("Consulta 3", consultas.consulta3());
        mostrar("Consulta 4", consultas.consulta4());
        mostrar("Consulta 5", consultas.consulta5());
    }

    private void mostrar(String texto, List<Object[]> resultado_consultas) {
        System.out.println(texto);
        resultado_consultas.forEach(fila -> System.out.println(Arrays.toString(fila)));
    }















    public static void main(String[] args) {
        SpringApplication.run(Practica8SpringBootSergioLunaApplication.class, args);

    }





}

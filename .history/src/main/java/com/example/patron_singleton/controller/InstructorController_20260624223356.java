package com.example.patron_singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.patron_singleton.service.EstadisticaService;

@RestController
@RequestMapping("/Instructores")
public class InstructorController {
    
    private final EstadisticaService estadisticaService;

    public InstructorController(EstadisticaService estadisticaService){
        this.estadisticaService = estadisticaService;
    }

    @GetMapping
    public String listaInstructores(){
        int numeroConsulta = estadisticaService.incrementarInstructores();
        return ("Lista de instructores. (Consulta Nro: ) " + numeroConsulta + ")");
    }
}

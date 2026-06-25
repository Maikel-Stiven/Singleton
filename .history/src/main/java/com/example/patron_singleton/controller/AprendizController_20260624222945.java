package com.example.patron_singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.patron_singleton.service.EstadisticaService;

@RestController
@RequestMapping("/Aprendices")
public class AprendizController {
    
    private final EstadisticaService estadisticaService;

    public AprendizController(EstadisticaService estadisticaService){
        this.estadisticaService = estadisticaService;
    }

    @GetMapping
    public String listaAprendices(){
        int numeroConsulta = estadisticaService.incrementarAprendices();
        return "Lista de aprendices. (consulta nro: " + numeroConsulta + ")";
    }
}

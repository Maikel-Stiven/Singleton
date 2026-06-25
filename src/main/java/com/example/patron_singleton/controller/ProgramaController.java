package com.example.patron_singleton.controller;

import com.example.patron_singleton.service.EstadisticaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Programas")
public class ProgramaController {

    private final EstadisticaService estadisticaService;

    public ProgramaController(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @GetMapping
    public String listarProgramas() {
        int numeroConsulta = estadisticaService.incrementarProgramas();
        return "Lista de programas de formación. (Consulta Nro: " + numeroConsulta + ")";
    }
}
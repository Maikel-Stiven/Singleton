package com.example.patron_singleton.controller;

import com.example.patron_singleton.service.EstadisticaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/estadisticas")
public class EstadisticaController {

    private final EstadisticaService estadisticaService;

    public EstadisticaController(EstadisticaService estadisticaService) {
        this.estadisticaService = estadisticaService;
    }

    @GetMapping
    public Map<String, Object> obtenerEstadisticas(){
        return Map.of(
            "total de consultas acumuladas", estadisticaService.obtenerConsultas(),
            "detalles", Map.of(
                "Aprendices", estadisticaService.getConsultaAprendices(),
                "Instructores", estadisticaService.getConsultaInstructores(),
                "Programas", estadisticaService.getConsultaProgramas()
            )

        );
    }
}
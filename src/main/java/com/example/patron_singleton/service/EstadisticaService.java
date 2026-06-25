package com.example.patron_singleton.service;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {
    
    private final AtomicInteger consultaAprendices = new AtomicInteger(0);
    private final AtomicInteger consultaInstructores =  new AtomicInteger(0);
    private final AtomicInteger consultaProgramas = new AtomicInteger(0);

    public int incrementarAprendices(){
        return this.consultaAprendices.incrementAndGet();
    }

    public int incrementarInstructores(){
        return this.consultaInstructores.incrementAndGet();
    }

    public int incrementarProgramas(){
        return this.consultaProgramas.incrementAndGet();
    }

    public int getConsultaAprendices(){
        return this.consultaAprendices.get();
    }
    
    public int getConsultaInstructores(){
        return this.consultaInstructores.get();
    }

    public int getConsultaProgramas(){
        return this.consultaProgramas.get();
    }

    public int obtenerConsultas (){
        return this.consultaAprendices.get() +
                this.consultaInstructores.get() +
                this.consultaProgramas.get();
    }
}

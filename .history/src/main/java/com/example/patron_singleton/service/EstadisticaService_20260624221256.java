package com.example.patron_singleton.service;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {
    
    private final AtomicInteger consultaAprendices = new AtomicInteger(0);
    private final AtomicInteger consultaInstructores =  new AtomicInteger(0);
    private final AtomicInteger consultaProgramas = new AtomicInteger(0);

    public void 
}

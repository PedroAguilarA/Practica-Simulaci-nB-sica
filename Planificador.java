/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simulacionbasica;

import java.util.Comparator;

import java.util.PriorityQueue;


/**
 *
 * @author danpe
 */
public class Planificador {
    private PriorityQueue<Proceso> cola;
    private long contador;

    public Planificador() {
        // Orden: primero prioridad, luego orden de llegada
        cola = new PriorityQueue<>(new Comparator<Proceso>() {
            @Override
            public int compare(Proceso p1, Proceso p2) {
                if (p1.getPrioridad() != p2.getPrioridad()) {
                    return Integer.compare(p2.getPrioridad(), p1.getPrioridad()); 
                } else {
                    return Long.compare(p1.getOrdenLlegada(), p2.getOrdenLlegada()); 
                }
            }
        });
        contador = 0;
    }

    public void agregarProceso(Proceso p) {
        p.setOrdenLlegada(contador++);
        p.setEstado(Estado.LISTO);
        cola.add(p);
        System.out.println("Agregado: " + p);
    }

    public void ejecutar() {
        while (!cola.isEmpty()) {
            Proceso actual = cola.poll();
            actual.setEstado(Estado.EJECUTANDO);
            System.out.println("Ejecutando: " + actual);

            try {
                Thread.sleep(actual.getDuracionMs()); // simula ejecución
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            actual.setEstado(Estado.TERMINADO);
            System.out.println("Terminado: " + actual);
        }
    }
}

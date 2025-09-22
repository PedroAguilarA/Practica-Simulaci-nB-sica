/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simulacionbasica;

/**
 *
 * @author danpe
 */
public class Proceso {
    private int id;
    private String nombre;
    private Estado estado;
    private long duracionMs;
    private int prioridad; //0 es baja - 1 es media - 2 es alta
    private long ordenLlegada;

    public Proceso(int id, String nombre, Estado estado, long duracionMs, int prioridad, long ordenLlegada) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estado;
        this.duracionMs = duracionMs;
        this.prioridad = prioridad;
        this.ordenLlegada = ordenLlegada;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public long getDuracionMs() {
        return duracionMs;
    }

    public void setDuracionMs(long duracionMs) {
        this.duracionMs = duracionMs;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    public long getOrdenLlegada() {
        return ordenLlegada;
    }

    public void setOrdenLlegada(long ordenLlegada) {
        this.ordenLlegada = ordenLlegada;
    }

    @Override
    public String toString() {
        return "Proceso{" + "id=" + id + ", nombre=" + nombre + ", estado=" + estado + ", duracionMs=" + duracionMs + ", prioridad=" + prioridad + ", ordenLlegada=" + ordenLlegada + '}';
    }
    

    
    
}

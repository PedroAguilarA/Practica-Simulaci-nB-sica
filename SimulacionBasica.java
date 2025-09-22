/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simulacionbasica;

/**
 *
 * @author danpe
 */
public class SimulacionBasica {

    public static void main(String[] args) {
       Planificador planificador = new Planificador();

        
        Proceso p1 = new Proceso(1, "Spotify", Estado.NUEVO, 500, 2, 0);
        Proceso p2 = new Proceso(2, "Xbox", Estado.NUEVO, 300, 3, 0);
        Proceso p3 = new Proceso(3, "Geforce", Estado.NUEVO, 700, 1, 0);
        Proceso p4 = new Proceso(4, "Nvidia", Estado.NUEVO, 200, 2, 0);
        Proceso p5 = new Proceso(5, "Steam", Estado.NUEVO, 400, 3, 0);
        Proceso p6 = new Proceso(6, "Epic", Estado.NUEVO, 350, 1, 0);
        Proceso p7 = new Proceso(7, "Google", Estado.NUEVO, 600, 2, 0);
        Proceso p8 = new Proceso(8, "Netbeans", Estado.NUEVO, 250, 3, 0);
        Proceso p9 = new Proceso(9, "Unity", Estado.NUEVO, 800, 1, 0);
        Proceso p10 = new Proceso(10, "Brave", Estado.NUEVO, 150, 2, 0);

        planificador.agregarProceso(p1);
        planificador.agregarProceso(p2);
        planificador.agregarProceso(p3);
        planificador.agregarProceso(p4);
        planificador.agregarProceso(p5);
        planificador.agregarProceso(p6);
        planificador.agregarProceso(p7);
        planificador.agregarProceso(p8);
        planificador.agregarProceso(p9);
        planificador.agregarProceso(p10);


        planificador.ejecutar();  
        
    }
}

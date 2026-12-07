/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hilos;

import controlador.ControladorSolicitud;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import modelo.Solicitud;

/**
 *
 * @author Aaron
 */
public class ProcesadorSolicitudes implements Runnable {

    private final ConcurrentLinkedQueue<Solicitud> cola;
    private final CountDownLatch inicio;
    private final ControladorSolicitud controlador;

    public ProcesadorSolicitudes(ConcurrentLinkedQueue<Solicitud> cola, CountDownLatch inicio,
            ControladorSolicitud controlador) {
        this.cola = cola;
        this.inicio = inicio;
        this.controlador = controlador;
    }

    @Override
    public void run() {
        Thread primero = new Thread(new TrabajadorSolicitudes(cola, inicio, controlador), "Hilo 1");
        Thread segundo = new Thread(new TrabajadorSolicitudes(cola, inicio, controlador), "Hilo 2");
        primero.start();
        segundo.start();
        try {
            primero.join();
            segundo.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        controlador.finalizarProcesamiento();
    }
}


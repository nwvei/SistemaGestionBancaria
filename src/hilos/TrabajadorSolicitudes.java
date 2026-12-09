/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hilos;

import controlador.ControladorSolicitud;
import excepciones.DatosInvalidosException;
import java.sql.SQLException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import modelo.EstadoSolicitud;
import modelo.OperacionDAO;
import modelo.ResultadoOperacion;
import modelo.Solicitud;

/**
 *
 * @author Aaron
 */
public class TrabajadorSolicitudes implements Runnable {

    private final ConcurrentLinkedQueue<Solicitud> cola;
    private final CountDownLatch inicio;
    private final ControladorSolicitud controlador;
    private final OperacionDAO operaciones = new OperacionDAO();

    public TrabajadorSolicitudes(ConcurrentLinkedQueue<Solicitud> cola, CountDownLatch inicio,
            ControladorSolicitud controlador) {
        this.cola = cola;
        this.inicio = inicio;
        this.controlador = controlador;
    }

    @Override
    public void run() {
        boolean coordinar = inicio != null;
        Solicitud solicitud = cola.poll();
        while (solicitud != null) {
            procesar(solicitud, coordinar);
            coordinar = false;
            solicitud = cola.poll();
        }
    }

    private void procesar(Solicitud solicitud, boolean coordinar) {
        String hilo = Thread.currentThread().getName();
        controlador.actualizarSolicitud(solicitud, EstadoSolicitud.PROCESANDO, "En proceso", hilo);
        try {
            if (coordinar) {
                esperarInicio();
            }
            ResultadoOperacion resultado = operaciones.ejecutar(solicitud.getTipo(), solicitud.getOrigen(),
                    solicitud.getDestino(), solicitud.getMonto(), false);
            EstadoSolicitud estado = resultado.isAplicada() ? EstadoSolicitud.APLICADA : EstadoSolicitud.RECHAZADA;
            controlador.actualizarSolicitud(solicitud, estado, resultado.getMensaje(), hilo);
        } catch (DatosInvalidosException e) {
            controlador.actualizarSolicitud(solicitud, EstadoSolicitud.RECHAZADA, e.getMessage(), hilo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            controlador.actualizarSolicitud(solicitud, EstadoSolicitud.ERROR, "El hilo fue interrumpido", hilo);
        } catch (SQLException | RuntimeException e) {
            controlador.actualizarSolicitud(solicitud, EstadoSolicitud.ERROR, e.getMessage(), hilo);
        }
    }

    private void esperarInicio() throws InterruptedException {
        inicio.countDown();
        if (!inicio.await(5, TimeUnit.SECONDS)) {
            throw new IllegalStateException("No fue posible coordinar los hilos");
        }
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.DatosInvalidosException;
import hilos.ProcesadorSolicitudes;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import javax.swing.SwingUtilities;
import modelo.Cuenta;
import modelo.EstadoSolicitud;
import modelo.ListaSolicitudes;
import modelo.Solicitud;
import modelo.TipoOperacion;
import utilidades.FormatoColones;
import utilidades.Validador;
import vista.Mensajes;
import vista.PanelOperaciones;

/**
 *
 * @author Aaron
 */
public class ControladorSolicitud {

    private final PanelOperaciones vista;
    private final ControladorPrincipal principal;
    private final ListaSolicitudes solicitudes = new ListaSolicitudes();
    private ArrayList<Solicitud> lote = new ArrayList<>();
    private boolean procesando;

    public ControladorSolicitud(PanelOperaciones vista, ControladorPrincipal principal) {
        this.vista = vista;
        this.principal = principal;
    }

    public boolean estaProcesando() {
        return procesando;
    }

    public void agregar() {
        TipoOperacion tipo = vista.getTipoOperacion();
        Cuenta origen = tipo.usaOrigen() ? vista.getCuentaOrigen() : null;
        Cuenta destino = tipo.usaDestino() ? vista.getCuentaDestino() : null;
        try {
            Validador.validarCuentas(tipo, origen, destino);
            BigDecimal monto = FormatoColones.convertir(vista.getMonto());
            solicitudes.agregar(tipo, origen, destino, monto);
            vista.mostrarSolicitudes(solicitudes.getTodas());
            vista.limpiarMonto();
        } catch (DatosInvalidosException e) {
            Mensajes.advertir(vista, e.getMessage());
        }
    }

    public void quitar() {
        int fila = vista.getFilaSolicitud();
        if (fila < 0 || fila >= solicitudes.getTodas().size()) {
            Mensajes.advertir(vista, "Seleccione en la tabla la solicitud que desea quitar.");
            return;
        }
        if (!solicitudes.quitar(solicitudes.getTodas().get(fila))) {
            Mensajes.advertir(vista, "Solo se pueden quitar solicitudes pendientes.");
            return;
        }
        vista.mostrarSolicitudes(solicitudes.getTodas());
    }

    public void iniciar() {
        ArrayList<Solicitud> pendientes = solicitudes.getPendientes();
        if (procesando) {
            return;
        }
        if (pendientes.isEmpty()) {
            Mensajes.advertir(vista, "No hay solicitudes pendientes para procesar.");
            return;
        }
        CountDownLatch inicio = null;
        if (vista.isPruebaControlada()) {
            if (!sonDosRetirosDeUnaCuenta(pendientes)) {
                Mensajes.advertir(vista, "La prueba controlada necesita exactamente dos retiros pendientes "
                        + "sobre la misma cuenta.");
                return;
            }
            inicio = new CountDownLatch(2);
        }
        lote = pendientes;
        procesando = true;
        principal.bloquearAcciones(true);
        vista.mostrarEstadoProceso("Procesando " + lote.size() + " solicitudes con dos hilos...");
        ConcurrentLinkedQueue<Solicitud> cola = new ConcurrentLinkedQueue<>(pendientes);
        new Thread(new ProcesadorSolicitudes(cola, inicio, this), "Coordinador").start();
    }

    private boolean sonDosRetirosDeUnaCuenta(ArrayList<Solicitud> pendientes) {
        if (pendientes.size() != 2) {
            return false;
        }
        Solicitud primera = pendientes.get(0);
        Solicitud segunda = pendientes.get(1);
        return primera.getTipo() == TipoOperacion.RETIRO
                && segunda.getTipo() == TipoOperacion.RETIRO
                && primera.getOrigen().getIdCuenta() == segunda.getOrigen().getIdCuenta();
    }

    public void actualizarSolicitud(Solicitud solicitud, EstadoSolicitud estado, String resultado, String hilo) {
        SwingUtilities.invokeLater(() -> {
            solicitud.actualizar(estado, resultado, hilo);
            vista.mostrarSolicitudes(solicitudes.getTodas());
        });
    }

    public void finalizarProcesamiento() {
        SwingUtilities.invokeLater(() -> {
            procesando = false;
            principal.bloquearAcciones(false);
            principal.actualizarDatos();
            String resumen = "Aplicadas: " + contar(EstadoSolicitud.APLICADA)
                    + "   Rechazadas: " + contar(EstadoSolicitud.RECHAZADA)
                    + "   Con error: " + contar(EstadoSolicitud.ERROR);
            vista.mostrarEstadoProceso("Último procesamiento — " + resumen);
            Mensajes.informar(vista, "Procesamiento finalizado.\n" + resumen);
        });
    }

    private int contar(EstadoSolicitud estado) {
        int cantidad = 0;
        for (Solicitud solicitud : lote) {
            if (solicitud.getEstado() == estado) {
                cantidad++;
            }
        }
        return cantidad;
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.util.ArrayList;

/**
 *
 * @author Aaron
 */
public class ListaSolicitudes {

    private final ArrayList<Solicitud> solicitudes = new ArrayList<>();
    private int siguienteId = 1;

    public void agregar(TipoOperacion tipo, Cuenta origen, Cuenta destino, BigDecimal monto) {
        solicitudes.add(new Solicitud(siguienteId, tipo, origen, destino, monto));
        siguienteId++;
    }

    public boolean quitar(Solicitud solicitud) {
        if (solicitud.getEstado() != EstadoSolicitud.PENDIENTE) {
            return false;
        }
        return solicitudes.remove(solicitud);
    }

    public ArrayList<Solicitud> getTodas() {
        return solicitudes;
    }

    public ArrayList<Solicitud> getPendientes() {
        ArrayList<Solicitud> pendientes = new ArrayList<>();
        for (Solicitud solicitud : solicitudes) {
            if (solicitud.getEstado() == EstadoSolicitud.PENDIENTE) {
                pendientes.add(solicitud);
            }
        }
        return pendientes;
    }
}


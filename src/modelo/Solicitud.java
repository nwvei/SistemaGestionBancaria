/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;

/**
 *
 * @author Aaron
 */
public class Solicitud {

    private final int id;
    private final TipoOperacion tipo;
    private final Cuenta origen;
    private final Cuenta destino;
    private final BigDecimal monto;
    private EstadoSolicitud estado;
    private String resultado;
    private String hilo;

    public Solicitud(int id, TipoOperacion tipo, Cuenta origen, Cuenta destino, BigDecimal monto) {
        this.id = id;
        this.tipo = tipo;
        this.origen = origen;
        this.destino = destino;
        this.monto = monto;
        this.estado = EstadoSolicitud.PENDIENTE;
        this.resultado = "En espera";
        this.hilo = "—";
    }

    public int getId() {
        return id;
    }

    public TipoOperacion getTipo() {
        return tipo;
    }

    public Cuenta getOrigen() {
        return origen;
    }

    public Cuenta getDestino() {
        return destino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public EstadoSolicitud getEstado() {
        return estado;
    }

    public String getResultado() {
        return resultado;
    }

    public String getHilo() {
        return hilo;
    }

    public void actualizar(EstadoSolicitud estado, String resultado, String hilo) {
        this.estado = estado;
        this.resultado = resultado;
        this.hilo = hilo;
    }
}


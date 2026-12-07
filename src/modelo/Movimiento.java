/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @author Aaron
 */
public class Movimiento {

    private final int idMovimiento;
    private final LocalDateTime fecha;
    private final TipoOperacion tipo;
    private final String cuentaOrigen;
    private final String cuentaDestino;
    private final BigDecimal monto;
    private final EstadoMovimiento estado;
    private final String detalle;

    public Movimiento(int idMovimiento, LocalDateTime fecha, TipoOperacion tipo, String cuentaOrigen,
            String cuentaDestino, BigDecimal monto, EstadoMovimiento estado, String detalle) {
        this.idMovimiento = idMovimiento;
        this.fecha = fecha;
        this.tipo = tipo;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
        this.estado = estado;
        this.detalle = detalle;
    }

    public int getIdMovimiento() {
        return idMovimiento;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public TipoOperacion getTipo() {
        return tipo;
    }

    public String getCuentaOrigen() {
        return cuentaOrigen;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public EstadoMovimiento getEstado() {
        return estado;
    }

    public String getDetalle() {
        return detalle;
    }
}

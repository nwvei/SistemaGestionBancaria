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
public class Cuenta {

    private final int idCuenta;
    private final int idCliente;
    private final String numeroCuenta;
    private final String propietario;
    private final BigDecimal saldo;
    private final LocalDateTime fechaApertura;
    private final EstadoCuenta estado;

    public Cuenta(int idCuenta, int idCliente, String numeroCuenta, String propietario,
            BigDecimal saldo, LocalDateTime fechaApertura, EstadoCuenta estado) {
        this.idCuenta = idCuenta;
        this.idCliente = idCliente;
        this.numeroCuenta = numeroCuenta;
        this.propietario = propietario;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
        this.estado = estado;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getPropietario() {
        return propietario;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public LocalDateTime getFechaApertura() {
        return fechaApertura;
    }

    public EstadoCuenta getEstado() {
        return estado;
    }

    public boolean estaActiva() {
        return estado == EstadoCuenta.ACTIVA;
    }

    public String getNumeroCorto() {
        return numeroCuenta.substring(0, Math.min(8, numeroCuenta.length()));
    }

    public String getEtiqueta() {
        return propietario + " (" + getNumeroCorto() + ")";
    }

    @Override
    public String toString() {
        return propietario + " — Cuenta " + getNumeroCorto();
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Aaron
 */
public class ResultadoOperacion {

    private final boolean aplicada;
    private final String mensaje;

    public ResultadoOperacion(boolean aplicada, String mensaje) {
        this.aplicada = aplicada;
        this.mensaje = mensaje;
    }

    public boolean isAplicada() {
        return aplicada;
    }

    public String getMensaje() {
        return mensaje;
    }
}


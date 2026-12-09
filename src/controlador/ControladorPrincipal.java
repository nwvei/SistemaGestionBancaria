/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.SQLException;
import vista.Mensajes;
import vista.VentanaPrincipal;

/**
 *
 * @author Adriel
 */
public class ControladorPrincipal {

    private final VentanaPrincipal ventana;
    private final ControladorCliente clientes;
    private final ControladorCuenta cuentas;
    private final ControladorOperacion operaciones;
    private final ControladorSolicitud solicitudes;
    private final ControladorHistorial historial;

    public ControladorPrincipal(VentanaPrincipal ventana) {
        this.ventana = ventana;
        clientes = new ControladorCliente(ventana.getPanelClientes());
        cuentas = new ControladorCuenta(ventana.getPanelCuentas());
        operaciones = new ControladorOperacion(ventana.getPanelOperaciones());
        solicitudes = new ControladorSolicitud(ventana.getPanelOperaciones(), this);
        historial = new ControladorHistorial(ventana.getPanelHistorial());
        ventana.getPanelOperaciones().setControladores(operaciones, solicitudes);
        ventana.getPanelMenu().setControlador(this);
        ventana.setControlador(this);
    }

    public void iniciar() {
        mostrarMenu();
        ventana.setVisible(true);
        comprobarConexion();
    }

    private void comprobarConexion() {
        try (Connection con = ConexionBD.conectar()) {
            ventana.getPanelMenu().mostrarConexion("Conectado a la base de datos " + con.getCatalog());
        } catch (SQLException e) {
            ventana.getPanelMenu().mostrarConexion("Sin conexión con la base de datos");
            Mensajes.error(ventana, "No se pudo conectar con la base de datos:\n" + e.getMessage());
        }
    }

    public void mostrarMenu() {
        ventana.mostrarPanel("menu", "Sistema de gestión bancaria");
    }

    public void mostrarClientes() {
        ventana.mostrarPanel("clientes", "Gestión de clientes");
        clientes.actualizar();
    }

    public void mostrarCuentas() {
        ventana.mostrarPanel("cuentas", "Gestión de cuentas bancarias");
        cuentas.actualizar();
    }

    public void mostrarOperaciones() {
        ventana.mostrarPanel("operaciones", "Operaciones bancarias");
        operaciones.actualizar();
    }

    public void mostrarHistorial() {
        ventana.mostrarPanel("historial", "Historial de movimientos");
        historial.actualizar();
    }

    public void bloquearAcciones(boolean bloquear) {
        ventana.getPanelClientes().habilitarAcciones(!bloquear);
        ventana.getPanelCuentas().habilitarAcciones(!bloquear);
        ventana.getPanelOperaciones().habilitarAcciones(!bloquear);
    }

    public void actualizarDatos() {
        operaciones.actualizar();
        cuentas.actualizar();
        historial.actualizar();
    }

    public void cerrarAplicacion() {
        if (solicitudes.estaProcesando()) {
            Mensajes.advertir(ventana, "Espere a que finalice el procesamiento de solicitudes.");
            return;
        }
        ventana.dispose();
        System.exit(0);
    }
}

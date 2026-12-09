/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.SQLException;
import java.util.ArrayList;
import modelo.Cliente;
import modelo.ClienteDAO;
import modelo.Cuenta;
import modelo.CuentaDAO;
import utilidades.FormatoColones;
import vista.Mensajes;
import vista.PanelCuentas;

/**
 *
 * @author Adriel
 */
public class ControladorCuenta {

    private final PanelCuentas vista;
    private final CuentaDAO cuentaDAO = new CuentaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private ArrayList<Cuenta> cuentas = new ArrayList<>();
    private boolean cargandoClientes;

    public ControladorCuenta(PanelCuentas vista) {
        this.vista = vista;
        vista.setControlador(this);
    }

    public void actualizar() {
        try {
            cargandoClientes = true;
            vista.mostrarClientes(clienteDAO.listar(""));
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudieron consultar los clientes:\n" + e.getMessage());
        } finally {
            cargandoClientes = false;
        }
        cargarCuentas();
    }

    public void filtrar() {
        if (!cargandoClientes) {
            cargarCuentas();
        }
    }

    private void cargarCuentas() {
        try {
            Cliente filtro = vista.getClienteFiltro();
            if (filtro == null || filtro.getIdCliente() == 0) {
                cuentas = cuentaDAO.listar();
            } else {
                cuentas = cuentaDAO.listarPorCliente(filtro.getIdCliente());
            }
            vista.mostrarCuentas(cuentas);
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudieron consultar las cuentas:\n" + e.getMessage());
        }
    }

    public void crear() {
        Cliente cliente = vista.getClienteSeleccionado();
        if (cliente == null) {
            Mensajes.advertir(vista, "Seleccione el cliente propietario de la cuenta.");
            return;
        }
        try {
            int idCuenta = cuentaDAO.crear(cliente.getIdCliente());
            Cuenta nueva = cuentaDAO.buscarPorId(idCuenta);
            cargarCuentas();
            Mensajes.informar(vista, "Cuenta creada correctamente.\nPropietario: " + nueva.getPropietario()
                    + "\nNúmero: " + nueva.getNumeroCuenta()
                    + "\nSaldo: " + FormatoColones.formatear(nueva.getSaldo()));
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo crear la cuenta:\n" + e.getMessage());
        }
    }

    public void cerrar() {
        int fila = vista.getFilaSeleccionada();
        if (fila < 0 || fila >= cuentas.size()) {
            Mensajes.advertir(vista, "Seleccione en la tabla la cuenta que desea cerrar.");
            return;
        }
        Cuenta cuenta = cuentas.get(fila);
        if (!Mensajes.confirmar(vista, "¿Desea cerrar la cuenta de " + cuenta.getPropietario()
                + "?\n" + cuenta.getNumeroCuenta())) {
            return;
        }
        try {
            if (cuentaDAO.cerrar(cuenta.getIdCuenta())) {
                cargarCuentas();
                Mensajes.informar(vista, "Cuenta cerrada correctamente.");
                return;
            }
            Cuenta actual = cuentaDAO.buscarPorId(cuenta.getIdCuenta());
            cargarCuentas();
            if (!actual.estaActiva()) {
                Mensajes.advertir(vista, "La cuenta ya está cerrada.");
            } else {
                Mensajes.advertir(vista, "No se puede cerrar la cuenta porque su saldo es "
                        + FormatoColones.formatear(actual.getSaldo()) + ". Debe estar en ₡0,00.");
            }
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo cerrar la cuenta:\n" + e.getMessage());
        }
    }
}

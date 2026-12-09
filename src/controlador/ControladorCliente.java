/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.DatosInvalidosException;
import java.sql.SQLException;
import java.util.ArrayList;
import modelo.Cliente;
import modelo.ClienteDAO;
import modelo.DatosPrueba;
import utilidades.Validador;
import vista.Mensajes;
import vista.PanelClientes;

/**
 *
 * @author Adriel
 */
public class ControladorCliente {

    private final PanelClientes vista;
    private final ClienteDAO dao = new ClienteDAO();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private Cliente seleccionado;

    public ControladorCliente(PanelClientes vista) {
        this.vista = vista;
        vista.setControlador(this);
    }

    public void actualizar() {
        limpiar();
    }

    public void buscar() {
        try {
            if (seleccionado != null) {
                seleccionado = null;
                vista.limpiarFormulario();
            }
            clientes = dao.listar(vista.getBusqueda());
            vista.mostrarClientes(clientes);
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudieron consultar los clientes:\n" + e.getMessage());
        }
    }

    public void seleccionar() {
        int fila = vista.getFilaSeleccionada();
        if (fila >= 0 && fila < clientes.size()) {
            seleccionado = clientes.get(fila);
            vista.cargarFormulario(seleccionado);
        }
    }

    public void registrar() {
        Cliente cliente = leerFormulario(0);
        try {
            Validador.validarCliente(cliente);
            if (dao.existeIdentificacion(cliente.getIdentificacion(), 0)) {
                Mensajes.advertir(vista, "Ya existe un cliente con la identificación " + cliente.getIdentificacion() + ".");
                return;
            }
            dao.registrar(cliente);
            limpiar();
            Mensajes.informar(vista, "Cliente registrado correctamente.");
        } catch (DatosInvalidosException e) {
            Mensajes.advertir(vista, e.getMessage());
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo registrar el cliente:\n" + e.getMessage());
        }
    }

    public void modificar() {
        if (seleccionado == null) {
            Mensajes.advertir(vista, "Seleccione en la tabla el cliente que desea modificar.");
            return;
        }
        Cliente cliente = leerFormulario(seleccionado.getIdCliente());
        try {
            Validador.validarCliente(cliente);
            if (dao.existeIdentificacion(cliente.getIdentificacion(), cliente.getIdCliente())) {
                Mensajes.advertir(vista, "Ya existe un cliente con la identificación " + cliente.getIdentificacion() + ".");
                return;
            }
            if (dao.modificar(cliente)) {
                limpiar();
                Mensajes.informar(vista, "Cliente modificado correctamente.");
            } else {
                limpiar();
                Mensajes.advertir(vista, "El cliente ya no existe.");
            }
        } catch (DatosInvalidosException e) {
            Mensajes.advertir(vista, e.getMessage());
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo modificar el cliente:\n" + e.getMessage());
        }
    }

    public void eliminar() {
        if (seleccionado == null) {
            Mensajes.advertir(vista, "Seleccione en la tabla el cliente que desea eliminar.");
            return;
        }
        try {
            if (dao.tieneCuentas(seleccionado.getIdCliente())) {
                Mensajes.advertir(vista, "No se puede eliminar a " + seleccionado.getNombre()
                        + " porque posee cuentas asociadas (activas o cerradas).");
                return;
            }
            if (!Mensajes.confirmar(vista, "¿Desea eliminar al cliente " + seleccionado.getNombre() + "?")) {
                return;
            }
            boolean eliminado = dao.eliminar(seleccionado.getIdCliente());
            limpiar();
            if (eliminado) {
                Mensajes.informar(vista, "Cliente eliminado correctamente.");
            } else {
                Mensajes.advertir(vista, "El cliente ya no existe.");
            }
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo eliminar el cliente:\n" + e.getMessage());
        }
    }

    public void cargarDatosPrueba() {
        if (!Mensajes.confirmar(vista, "¿Desea cargar los datos de prueba?\n"
                + "Cada cliente nuevo se registra con una cuenta y su saldo inicial.")) {
            return;
        }
        try {
            int nuevos = new DatosPrueba().cargar();
            limpiar();
            if (nuevos > 0) {
                Mensajes.informar(vista, "Datos de prueba cargados. Clientes nuevos: " + nuevos + ".");
            } else {
                Mensajes.informar(vista, "Los datos de prueba ya estaban cargados.");
            }
        } catch (DatosInvalidosException e) {
            Mensajes.advertir(vista, e.getMessage());
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudieron cargar los datos de prueba:\n" + e.getMessage());
        }
    }

    public void limpiar() {
        vista.limpiarFormulario();
        buscar();
    }

    private Cliente leerFormulario(int idCliente) {
        return new Cliente(idCliente, vista.getIdentificacion(), vista.getNombre(),
                vista.getTelefono(), vista.getCorreo());
    }
}

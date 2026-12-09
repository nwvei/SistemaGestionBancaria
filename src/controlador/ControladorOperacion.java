/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.DatosInvalidosException;
import java.math.BigDecimal;
import java.sql.SQLException;
import modelo.Cuenta;
import modelo.CuentaDAO;
import modelo.OperacionDAO;
import modelo.ResultadoOperacion;
import modelo.TipoOperacion;
import utilidades.FormatoColones;
import vista.Mensajes;
import vista.PanelOperaciones;

/**
 *
 * @author Adriel
 */
public class ControladorOperacion {

    private final PanelOperaciones vista;
    private final CuentaDAO cuentaDAO = new CuentaDAO();
    private final OperacionDAO operaciones = new OperacionDAO();

    public ControladorOperacion(PanelOperaciones vista) {
        this.vista = vista;
    }

    public void actualizar() {
        try {
            vista.mostrarCuentas(cuentaDAO.listarActivas());
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudieron consultar las cuentas:\n" + e.getMessage());
        }
        cambiarTipo();
    }

    public void cambiarTipo() {
        vista.adaptarCampos(vista.getTipoOperacion());
        vista.mostrarSaldos();
    }

    public void ejecutar() {
        TipoOperacion tipo = vista.getTipoOperacion();
        Cuenta origen = tipo.usaOrigen() ? vista.getCuentaOrigen() : null;
        Cuenta destino = tipo.usaDestino() ? vista.getCuentaDestino() : null;
        boolean simularError = tipo == TipoOperacion.TRANSFERENCIA && vista.isSimularError();
        try {
            BigDecimal monto = FormatoColones.convertir(vista.getMonto());
            ResultadoOperacion resultado = operaciones.ejecutar(tipo, origen, destino, monto, simularError);
            actualizar();
            if (resultado.isAplicada()) {
                vista.limpiarMonto();
                Mensajes.informar(vista, resultado.getMensaje() + ".\n" + tipo.getDescripcion() + " de "
                        + FormatoColones.formatear(monto));
            } else {
                Mensajes.advertir(vista, "Operación rechazada: " + resultado.getMensaje()
                        + ".\nSe registró el movimiento como rechazado y los saldos no cambiaron.");
            }
        } catch (DatosInvalidosException e) {
            Mensajes.advertir(vista, e.getMessage());
        } catch (SQLException e) {
            actualizar();
            Mensajes.error(vista, "Error técnico: " + e.getMessage()
                    + "\nNo se guardaron cambios (rollback). La operación no se repetirá automáticamente.");
        }
    }
}

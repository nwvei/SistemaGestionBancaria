/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.SQLException;
import modelo.MovimientoDAO;
import vista.Mensajes;
import vista.PanelHistorial;

/**
 *
 * @author Adriel
 */
public class ControladorHistorial {

    private final PanelHistorial vista;
    private final MovimientoDAO dao = new MovimientoDAO();

    public ControladorHistorial(PanelHistorial vista) {
        this.vista = vista;
        vista.setControlador(this);
    }

    public void actualizar() {
        try {
            vista.mostrarMovimientos(dao.listar(vista.getFiltro()));
        } catch (SQLException e) {
            Mensajes.error(vista, "No se pudo consultar el historial:\n" + e.getMessage());
        }
    }

    public void verTodos() {
        vista.limpiarFiltro();
        actualizar();
    }
}

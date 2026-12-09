/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import excepciones.DatosInvalidosException;
import java.math.BigDecimal;
import java.sql.SQLException;

/**
 *
 * @author Aaron
 */
public class DatosPrueba {

    private static final String[][] CLIENTES = {
        {"1001", "Ana López", "88880001", "ana@ejemplo.com", "100000"},
        {"1002", "Luis Mora", "88880002", "luis@ejemplo.com", "50000"},
        {"1003", "María Ruiz", "88880003", "maria@ejemplo.com", "10000"},
        {"2001", "Carlos Jiménez", "88880004", "carlos@ejemplo.com", "50000"},
        {"2002", "Sofía Castro", "88880005", "sofia@ejemplo.com", "50000"},
        {"2003", "Diego Vargas", "88880006", "diego@ejemplo.com", "20000"}
    };

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final CuentaDAO cuentaDAO = new CuentaDAO();
    private final OperacionDAO operacionDAO = new OperacionDAO();

    public int cargar() throws SQLException, DatosInvalidosException {
        int nuevos = 0;
        for (String[] datos : CLIENTES) {
            if (!clienteDAO.existeIdentificacion(datos[0], 0)) {
                clienteDAO.registrar(new Cliente(0, datos[0], datos[1], datos[2], datos[3]));
                int idCuenta = cuentaDAO.crear(buscarIdCliente(datos[0]));
                operacionDAO.ejecutar(TipoOperacion.DEPOSITO, null, cuentaDAO.buscarPorId(idCuenta),
                        new BigDecimal(datos[4]), false);
                nuevos++;
            }
        }
        return nuevos;
    }

    private int buscarIdCliente(String identificacion) throws SQLException {
        for (Cliente cliente : clienteDAO.listar(identificacion)) {
            if (cliente.getIdentificacion().equals(identificacion)) {
                return cliente.getIdCliente();
            }
        }
        throw new SQLException("No se encontró el cliente " + identificacion + ".");
    }
}


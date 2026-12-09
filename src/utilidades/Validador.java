/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import excepciones.DatosInvalidosException;
import java.math.BigDecimal;
import modelo.Cliente;
import modelo.Cuenta;
import modelo.TipoOperacion;

/**
 *
 * @author Aaron
 */
public class Validador {

    public static final BigDecimal MONTO_MAXIMO = new BigDecimal("9999999999999.99");

    public static void validarCliente(Cliente cliente) throws DatosInvalidosException {
        if (cliente.getIdentificacion().isEmpty() || cliente.getNombre().isEmpty()
                || cliente.getTelefono().isEmpty() || cliente.getCorreo().isEmpty()) {
            throw new DatosInvalidosException("La identificación, el nombre, el teléfono y el correo son obligatorios.");
        }
        if (cliente.getIdentificacion().length() > 20) {
            throw new DatosInvalidosException("La identificación admite máximo 20 caracteres.");
        }
        if (cliente.getNombre().length() > 120) {
            throw new DatosInvalidosException("El nombre admite máximo 120 caracteres.");
        }
        if (cliente.getTelefono().length() > 20) {
            throw new DatosInvalidosException("El teléfono admite máximo 20 caracteres.");
        }
        if (cliente.getCorreo().length() > 120
                || !cliente.getCorreo().matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
            throw new DatosInvalidosException("El correo electrónico no tiene un formato válido.");
        }
    }

    public static void validarMonto(BigDecimal monto) throws DatosInvalidosException {
        if (monto == null || monto.signum() <= 0) {
            throw new DatosInvalidosException("El monto debe ser mayor que cero.");
        }
        if (monto.stripTrailingZeros().scale() > 2) {
            throw new DatosInvalidosException("El monto admite máximo dos decimales.");
        }
        if (monto.compareTo(MONTO_MAXIMO) > 0) {
            throw new DatosInvalidosException("El monto supera la capacidad permitida por la base de datos.");
        }
    }

    public static void validarCuentas(TipoOperacion tipo, Cuenta origen, Cuenta destino)
            throws DatosInvalidosException {
        if (tipo.usaOrigen() && origen == null) {
            throw new DatosInvalidosException("Seleccione la cuenta de origen.");
        }
        if (tipo.usaDestino() && destino == null) {
            throw new DatosInvalidosException("Seleccione la cuenta de destino.");
        }
        if (tipo == TipoOperacion.TRANSFERENCIA && origen.getIdCuenta() == destino.getIdCuenta()) {
            throw new DatosInvalidosException("Las cuentas de origen y destino deben ser diferentes.");
        }
    }
}


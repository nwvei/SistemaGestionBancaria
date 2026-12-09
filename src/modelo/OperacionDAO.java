/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Conexion.ConexionBD;
import excepciones.DatosInvalidosException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import utilidades.Validador;

/**
 *
 * @author Aaron
 */
public class OperacionDAO {

    public ResultadoOperacion ejecutar(TipoOperacion tipo, Cuenta origen, Cuenta destino,
            BigDecimal monto, boolean simularError) throws SQLException, DatosInvalidosException {
        Validador.validarCuentas(tipo, origen, destino);
        Validador.validarMonto(monto);
        switch (tipo) {
            case DEPOSITO:
                return depositar(destino.getIdCuenta(), monto);
            case RETIRO:
                return retirar(origen.getIdCuenta(), monto);
            default:
                return transferir(origen.getIdCuenta(), destino.getIdCuenta(), monto, simularError);
        }
    }

    private ResultadoOperacion depositar(int idDestino, BigDecimal monto)
            throws SQLException, DatosInvalidosException {
        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);
            try {
                Cuenta destino = bloquearCuenta(con, idDestino);
                String rechazo = revisarDestino(destino, monto);
                if (rechazo == null) {
                    actualizarSaldo(con, idDestino, monto);
                }
                return confirmar(con, TipoOperacion.DEPOSITO, null, idDestino, monto, rechazo);
            } catch (SQLException | DatosInvalidosException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private ResultadoOperacion retirar(int idOrigen, BigDecimal monto)
            throws SQLException, DatosInvalidosException {
        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);
            try {
                Cuenta origen = bloquearCuenta(con, idOrigen);
                String rechazo = revisarOrigen(origen, monto);
                if (rechazo == null) {
                    actualizarSaldo(con, idOrigen, monto.negate());
                }
                return confirmar(con, TipoOperacion.RETIRO, idOrigen, null, monto, rechazo);
            } catch (SQLException | DatosInvalidosException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private ResultadoOperacion transferir(int idOrigen, int idDestino, BigDecimal monto, boolean simularError)
            throws SQLException, DatosInvalidosException {
        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);
            try {
                Cuenta menor = bloquearCuenta(con, Math.min(idOrigen, idDestino));
                Cuenta mayor = bloquearCuenta(con, Math.max(idOrigen, idDestino));
                Cuenta origen = menor.getIdCuenta() == idOrigen ? menor : mayor;
                Cuenta destino = menor.getIdCuenta() == idDestino ? menor : mayor;
                String rechazo = revisarOrigen(origen, monto);
                if (rechazo == null) {
                    rechazo = revisarDestino(destino, monto);
                }
                if (rechazo == null) {
                    actualizarSaldo(con, idOrigen, monto.negate());
                    if (simularError) {
                        throw new SQLException("Error simulado en la transferencia");
                    }
                    actualizarSaldo(con, idDestino, monto);
                }
                return confirmar(con, TipoOperacion.TRANSFERENCIA, idOrigen, idDestino, monto, rechazo);
            } catch (SQLException | DatosInvalidosException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    private Cuenta bloquearCuenta(Connection con, int idCuenta) throws SQLException, DatosInvalidosException {
        String sql = "SELECT id_cuenta, id_cliente, numero_cuenta, saldo, fecha_apertura, estado "
                + "FROM cuentas WHERE id_cuenta = ? FOR UPDATE";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    throw new DatosInvalidosException("La cuenta seleccionada no existe.");
                }
                return new Cuenta(
                        rs.getInt("id_cuenta"),
                        rs.getInt("id_cliente"),
                        rs.getString("numero_cuenta"),
                        "",
                        rs.getBigDecimal("saldo"),
                        rs.getTimestamp("fecha_apertura").toLocalDateTime(),
                        EstadoCuenta.valueOf(rs.getString("estado")));
            }
        }
    }

    private String revisarOrigen(Cuenta origen, BigDecimal monto) {
        if (!origen.estaActiva()) {
            return "La cuenta de origen está cerrada";
        }
        if (origen.getSaldo().compareTo(monto) < 0) {
            return "Fondos insuficientes";
        }
        return null;
    }

    private String revisarDestino(Cuenta destino, BigDecimal monto) {
        if (!destino.estaActiva()) {
            return "La cuenta de destino está cerrada";
        }
        if (destino.getSaldo().add(monto).compareTo(Validador.MONTO_MAXIMO) > 0) {
            return "El saldo de destino superaría el máximo permitido";
        }
        return null;
    }

    private void actualizarSaldo(Connection con, int idCuenta, BigDecimal cambio) throws SQLException {
        String sql = "UPDATE cuentas SET saldo = saldo + ? WHERE id_cuenta = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBigDecimal(1, cambio);
            ps.setInt(2, idCuenta);
            if (ps.executeUpdate() != 1) {
                throw new SQLException("No se pudo actualizar el saldo de la cuenta.");
            }
        }
    }

    private ResultadoOperacion confirmar(Connection con, TipoOperacion tipo, Integer idOrigen,
            Integer idDestino, BigDecimal monto, String rechazo) throws SQLException {
        boolean aplicada = rechazo == null;
        EstadoMovimiento estado = aplicada ? EstadoMovimiento.APLICADO : EstadoMovimiento.RECHAZADO;
        String detalle = aplicada ? "Operación realizada correctamente" : rechazo;
        try (CallableStatement cs = con.prepareCall("{CALL sp_registrar_movimiento(?, ?, ?, ?, ?, ?)}")) {
            if (idOrigen == null) {
                cs.setNull(1, Types.INTEGER);
            } else {
                cs.setInt(1, idOrigen);
            }
            if (idDestino == null) {
                cs.setNull(2, Types.INTEGER);
            } else {
                cs.setInt(2, idDestino);
            }
            cs.setString(3, tipo.name());
            cs.setBigDecimal(4, monto);
            cs.setString(5, estado.name());
            cs.setString(6, detalle);
            cs.execute();
        }
        con.commit();
        return new ResultadoOperacion(aplicada, detalle);
    }
}


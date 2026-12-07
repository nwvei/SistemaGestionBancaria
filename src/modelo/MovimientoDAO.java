/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Aaron
 */
public class MovimientoDAO {

    public ArrayList<Movimiento> listar(String numeroCuenta) throws SQLException {
        ArrayList<Movimiento> movimientos = new ArrayList<>();
        String sql = "SELECT m.id_movimiento, m.fecha, m.tipo, o.numero_cuenta AS origen, "
                + "d.numero_cuenta AS destino, m.monto, m.estado, m.detalle FROM movimientos m "
                + "LEFT JOIN cuentas o ON o.id_cuenta = m.cuenta_origen "
                + "LEFT JOIN cuentas d ON d.id_cuenta = m.cuenta_destino ";
        if (!numeroCuenta.isEmpty()) {
            sql += "WHERE o.numero_cuenta LIKE ? OR d.numero_cuenta LIKE ? ";
        }
        sql += "ORDER BY m.fecha DESC, m.id_movimiento DESC";
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            if (!numeroCuenta.isEmpty()) {
                ps.setString(1, "%" + numeroCuenta + "%");
                ps.setString(2, "%" + numeroCuenta + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    movimientos.add(new Movimiento(
                            rs.getInt("id_movimiento"),
                            rs.getTimestamp("fecha").toLocalDateTime(),
                            TipoOperacion.valueOf(rs.getString("tipo")),
                            rs.getString("origen"),
                            rs.getString("destino"),
                            rs.getBigDecimal("monto"),
                            EstadoMovimiento.valueOf(rs.getString("estado")),
                            rs.getString("detalle")));
                }
            }
        }
        return movimientos;
    }
}


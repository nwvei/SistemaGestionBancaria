/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Conexion.ConexionBD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

/**
 *
 * @author Aaron
 */
public class CuentaDAO {

    private static final String CONSULTA = "SELECT c.id_cuenta, c.id_cliente, c.numero_cuenta, l.nombre, "
            + "c.saldo, c.fecha_apertura, c.estado FROM cuentas c "
            + "INNER JOIN clientes l ON l.id_cliente = c.id_cliente ";

    public int crear(int idCliente) throws SQLException {
        try (Connection con = ConexionBD.conectar();
                CallableStatement cs = con.prepareCall("{CALL sp_crear_cuenta(?, ?)}")) {
            cs.setInt(1, idCliente);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.execute();
            return cs.getInt(2);
        }
    }

    public ArrayList<Cuenta> listar() throws SQLException {
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(CONSULTA + "ORDER BY c.id_cuenta")) {
            return leer(ps);
        }
    }

    public ArrayList<Cuenta> listarPorCliente(int idCliente) throws SQLException {
        String sql = CONSULTA + "WHERE c.id_cliente = ? ORDER BY c.id_cuenta";
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return leer(ps);
        }
    }

    public ArrayList<Cuenta> listarActivas() throws SQLException {
        String sql = CONSULTA + "WHERE c.estado = ? ORDER BY c.id_cuenta";
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, EstadoCuenta.ACTIVA.name());
            return leer(ps);
        }
    }

    public Cuenta buscarPorId(int idCuenta) throws SQLException {
        String sql = CONSULTA + "WHERE c.id_cuenta = ?";
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            ArrayList<Cuenta> cuentas = leer(ps);
            if (cuentas.isEmpty()) {
                return null;
            }
            return cuentas.get(0);
        }
    }

    public boolean cerrar(int idCuenta) throws SQLException {
        String sql = "UPDATE cuentas SET estado = 'CERRADA' "
                + "WHERE id_cuenta = ? AND estado = 'ACTIVA' AND saldo = 0";
        try (Connection con = ConexionBD.conectar();
                PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCuenta);
            return ps.executeUpdate() == 1;
        }
    }

    private ArrayList<Cuenta> leer(PreparedStatement ps) throws SQLException {
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cuentas.add(new Cuenta(
                        rs.getInt("id_cuenta"),
                        rs.getInt("id_cliente"),
                        rs.getString("numero_cuenta"),
                        rs.getString("nombre"),
                        rs.getBigDecimal("saldo"),
                        rs.getTimestamp("fecha_apertura").toLocalDateTime(),
                        EstadoCuenta.valueOf(rs.getString("estado"))));
            }
        }
        return cuentas;
    }
}


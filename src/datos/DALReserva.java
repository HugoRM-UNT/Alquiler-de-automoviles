/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidades.*;
import java.sql.*;
import java.util.*;
import static javax.swing.JOptionPane.showMessageDialog;

/**
 *
 * @author rebaz
 */

public class DALReserva {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static int insertarReserva(Reserva reserva) {
        int reservaId = -1;
        CallableStatement cs = null;
        try {
            cn = Conexion.realizarConexion();
            cs = cn.prepareCall("{CALL sp_registrar_reserva(?, ?, ?, ?, ?, ?)}");
            cs.setInt(1, reserva.getClienteId());
            cs.setInt(2, reserva.getAgenciaId());
            cs.setTimestamp(3, new java.sql.Timestamp(reserva.getFechaInicio().getTime()));
            cs.setTimestamp(4, new java.sql.Timestamp(reserva.getFechaFin().getTime()));
            cs.setBoolean(5, reserva.isEntregado());
            cs.registerOutParameter(6, java.sql.Types.INTEGER);

            cs.execute();
            reservaId = cs.getInt(6);

        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                if(cs != null) cs.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return reservaId;
    }

    public static Reserva obtenerReserva(int reservaId) {
        Reserva reserva = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Reserva where reserva_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();
            if(rs.next()) {
                reserva = new Reserva(
                    rs.getInt("reserva_id"),
                    rs.getInt("cliente_id"),
                    rs.getInt("agencia_id"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getDouble("precio_total"),
                    rs.getBoolean("entregado")
                );
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                rs.close();
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return reserva;
    }

    public static ArrayList<Reserva> listarReservas() {
        ArrayList<Reserva> reservas = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            st = cn.createStatement();
            String sql = "select * from Reserva";
            rs = st.executeQuery(sql);
            while(rs.next()) {
                reservas.add(new Reserva(
                    rs.getInt("reserva_id"),
                    rs.getInt("cliente_id"),
                    rs.getInt("agencia_id"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getDouble("precio_total"),
                    rs.getBoolean("entregado")
                ));
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                rs.close();
                st.close();
                cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return reservas;
    }

    public static ArrayList<Reserva> buscarPorClienteId(int clienteId) {
        ArrayList<Reserva> reservas = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            String sql = "SELECT * FROM Reserva WHERE cliente_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, clienteId);
            rs = ps.executeQuery();
            while (rs.next()) {
                reservas.add(new Reserva(
                    rs.getInt("reserva_id"),
                    rs.getInt("cliente_id"),
                    rs.getInt("agencia_id"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getDouble("precio_total"),
                    rs.getBoolean("entregado")
                ));
            }
        } catch (ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return reservas;
    }

    public static ArrayList<Reserva> buscarPorFechas(Timestamp fechaInicio, Timestamp fechaFin) {
        ArrayList<Reserva> reservas = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            String sql = "SELECT * FROM Reserva WHERE fecha_inicio >= ? AND fecha_fin <= ?";
            ps = cn.prepareStatement(sql);
            ps.setTimestamp(1, fechaInicio);
            ps.setTimestamp(2, fechaFin);
            rs = ps.executeQuery();
            while (rs.next()) {
                reservas.add(new Reserva(
                    rs.getInt("reserva_id"),
                    rs.getInt("cliente_id"),
                    rs.getInt("agencia_id"),
                    rs.getTimestamp("fecha_inicio"),
                    rs.getTimestamp("fecha_fin"),
                    rs.getDouble("precio_total"),
                    rs.getBoolean("entregado")
                ));
            }
        } catch (ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return reservas;
    }

    public static String actualizarReserva(Reserva reserva) {
    String mensaje = null;
    try {
        cn = Conexion.realizarConexion();
        String sql = "UPDATE Reserva SET cliente_id=?, agencia_id=?, fecha_inicio=?, fecha_fin=?, precio_total=?, entregado=? WHERE reserva_id=?";
        ps = cn.prepareStatement(sql);
        ps.setInt(1, reserva.getClienteId());
        ps.setInt(2, reserva.getAgenciaId());
        ps.setTimestamp(3, new java.sql.Timestamp(reserva.getFechaInicio().getTime()));
        ps.setTimestamp(4, new java.sql.Timestamp(reserva.getFechaFin().getTime()));
        ps.setDouble(5, reserva.getPrecioTotal());
        ps.setBoolean(6, reserva.isEntregado());
        ps.setInt(7, reserva.getReservaId());
        ps.executeUpdate();
    } catch(ClassNotFoundException | SQLException ex) {
        mensaje = ex.getMessage();
    } finally {
        try {
            if (ps != null) ps.close();
            if (cn != null) cn.close();
        } catch(SQLException ex) {
            mensaje = ex.getMessage();
        }
    }
    return mensaje;
}

public static String eliminarReserva(int reservaId) {
    String mensaje = null;
    try {
        cn = Conexion.realizarConexion();
        String sql = "DELETE FROM Reserva WHERE reserva_id=?";
        ps = cn.prepareStatement(sql);
        ps.setInt(1, reservaId);
        ps.executeUpdate();
    } catch(ClassNotFoundException | SQLException ex) {
        mensaje = ex.getMessage();
    } finally {
        try {
            if (ps != null) ps.close();
            if (cn != null) cn.close();
        } catch(SQLException ex) {
            mensaje = ex.getMessage();
        }
    }
    return mensaje;
}

public static ArrayList<Reserva> listarReservasPorCliente(int clienteId) {
    ArrayList<Reserva> lista = new ArrayList<>();
    try {
        cn = Conexion.realizarConexion();
        String sql = "SELECT * FROM Reserva WHERE cliente_id = ?";
        ps = cn.prepareStatement(sql);
        ps.setInt(1, clienteId);
        rs = ps.executeQuery();
        while (rs.next()) {
            Reserva reserva = new Reserva(
                rs.getInt("reserva_id"),
                rs.getInt("cliente_id"),
                rs.getInt("agencia_id"),
                rs.getTimestamp("fecha_inicio"),
                rs.getTimestamp("fecha_fin"),
                rs.getDouble("precio_total"),
                rs.getBoolean("entregado")
            );
            lista.add(reserva);
        }
    } catch(Exception ex) {
        showMessageDialog(null, ex.getMessage(), "Error", 0);
    } finally {
        try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch(Exception ex) {}
    }
    return lista;
}

public static ArrayList<Reserva> buscarPorAgenciaId(int agenciaId) {
    ArrayList<Reserva> lista = new ArrayList<>();
    try {
        cn = Conexion.realizarConexion();
        String sql = "SELECT * FROM Reserva WHERE agencia_id = ?";
        ps = cn.prepareStatement(sql);
        ps.setInt(1, agenciaId);
        rs = ps.executeQuery();
        while (rs.next()) {
            Reserva reserva = new Reserva(
                rs.getInt("reserva_id"),
                rs.getInt("cliente_id"),
                rs.getInt("agencia_id"),
                rs.getTimestamp("fecha_inicio"),
                rs.getTimestamp("fecha_fin"),
                rs.getDouble("precio_total"),
                rs.getBoolean("entregado")
            );
            lista.add(reserva);
        }
    } catch(Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", 0);
    } finally {
        try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch(Exception ex) {}
    }
    return lista;
}
}

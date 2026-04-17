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

public class DALAutomovil {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static String insertarAutomovil(Automovil automovil) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "INSERT INTO Automovil (placa, modelo, color, marca, garaje_id, estado) VALUES (?, ?, ?, ?, ?, ?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, automovil.getPlaca());
            ps.setString(2, automovil.getModelo());
            ps.setString(3, automovil.getColor());
            ps.setString(4, automovil.getMarca());
            ps.setInt(5, automovil.getGarajeId());
            ps.setString(6, automovil.getEstado());
            ps.executeUpdate();
        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static Automovil obtenerAutomovil(String placa) {
        Automovil automovil = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Automovil where placa = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, placa);
            rs = ps.executeQuery();
            if(rs.next()) {
                automovil = new Automovil(
                    rs.getString("placa"),
                    rs.getString("modelo"),
                    rs.getString("color"),
                    rs.getString("marca"),
                    rs.getInt("garaje_id"),
                    rs.getString("estado") // <-- Estado agregado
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
        return automovil;
    }

    public static ArrayList<Automovil> listarAutomoviles() {
        ArrayList<Automovil> automoviles = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            st = cn.createStatement();
            String sql = "SELECT a.*, g.ubicacion AS garaje_nombre " +
                         "FROM Automovil a " +
                         "LEFT JOIN Garaje g ON a.garaje_id = g.garaje_id";
            rs = st.executeQuery(sql);
            while(rs.next()) {
                automoviles.add(new Automovil(
                    rs.getString("placa"),
                    rs.getString("modelo"),
                    rs.getString("color"),
                    rs.getString("marca"),
                    rs.getInt("garaje_id"),
                    rs.getString("estado") // <-- Estado agregado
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
        return automoviles;
    }

    public static ArrayList<Automovil> listarAutomovilesPorGaraje(int garajeId) {
        ArrayList<Automovil> lista = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            String sql = "SELECT * FROM Automovil WHERE garaje_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, garajeId);
            rs = ps.executeQuery();
            while (rs.next()) {
                Automovil auto = new Automovil(
                    rs.getString("placa"),
                    rs.getString("modelo"),
                    rs.getString("color"),
                    rs.getString("marca"),
                    rs.getInt("garaje_id"),
                    rs.getString("estado") // <-- Estado aquí
                );
                lista.add(auto);
            }
        } catch(Exception ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch(Exception ex) {}
        }
        return lista;
    }

    public static String actualizarAutomovil(Automovil automovil) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "UPDATE Automovil SET modelo=?, color=?, marca=?, garaje_id=?, estado=? WHERE placa=?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, automovil.getModelo());
            ps.setString(2, automovil.getColor());
            ps.setString(3, automovil.getMarca());
            ps.setInt(4, automovil.getGarajeId());
            ps.setString(5, automovil.getEstado());
            ps.setString(6, automovil.getPlaca());
            ps.executeUpdate();
        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static String eliminarAutomovil(String placa) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "DELETE FROM Automovil WHERE placa = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, placa);
            ps.executeUpdate();
        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                ps.close();
                cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static void actualizarEstado(String placa, String nuevoEstado) {
        try {
            cn = Conexion.realizarConexion();
            String sql = "UPDATE Automovil SET estado=? WHERE placa=?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, nuevoEstado);
            ps.setString(2, placa);
            ps.executeUpdate();
        } catch(Exception ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try { if (ps != null) ps.close(); if (cn != null) cn.close(); } catch(Exception ex) {}
        }
    }
}

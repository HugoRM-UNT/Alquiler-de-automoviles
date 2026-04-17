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

public class DALAgencia {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static String insertarAgencia(Agencia agencia) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "insert into Agencia(nombre, direccion) values (?, ?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, agencia.getNombre());
            ps.setString(2, agencia.getDireccion());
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

    public static Agencia obtenerAgencia(int agenciaId) {
        Agencia agencia = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Agencia where agencia_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, agenciaId);
            rs = ps.executeQuery();
            if(rs.next()) {
                agencia = new Agencia(rs.getInt(1), rs.getString(2), rs.getString(3));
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
        return agencia;
    }

    public static ArrayList<Agencia> listarAgencias() {
        ArrayList<Agencia> agencias = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            st = cn.createStatement();
            String sql = "select * from Agencia";
            rs = st.executeQuery(sql);
            while(rs.next()) {
                agencias.add(new Agencia(rs.getInt(1), rs.getString(2), rs.getString(3)));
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
        return agencias;
    }

    public static String actualizarAgencia(Agencia agencia) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "UPDATE Agencia SET nombre = ?, direccion = ? WHERE agencia_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, agencia.getNombre());
            ps.setString(2, agencia.getDireccion());
            ps.setInt(3, agencia.getAgenciaId());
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

    public static String eliminarAgencia(int agenciaId) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "DELETE FROM Agencia WHERE agencia_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, agenciaId);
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
}
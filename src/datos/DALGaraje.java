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

public class DALGaraje {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static String insertarGaraje(Garaje garaje) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "insert into Garaje(nombre, ubicacion) values (?, ?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, garaje.getNombre());
            ps.setString(2, garaje.getUbicacion());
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

    public static Garaje obtenerGaraje(int garajeId) {
        Garaje garaje = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Garaje where garaje_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, garajeId);
            rs = ps.executeQuery();
            if(rs.next()) {
                garaje = new Garaje(rs.getInt(1), rs.getString(2), rs.getString(3));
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
        return garaje;
    }

    public static ArrayList<Garaje> listarGarajes() {
        ArrayList<Garaje> garajes = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            st = cn.createStatement();
            String sql = "select * from Garaje";
            rs = st.executeQuery(sql);
            while(rs.next()) {
                garajes.add(new Garaje(rs.getInt(1), rs.getString(2), rs.getString(3)));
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
        return garajes;
    }

    public static String actualizarGaraje(Garaje garaje) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "UPDATE Garaje SET nombre = ?, ubicacion = ? WHERE garaje_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, garaje.getNombre());
            ps.setString(2, garaje.getUbicacion());
            ps.setInt(3, garaje.getGarajeId());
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

    public static String eliminarGaraje(int garajeId) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "DELETE FROM Garaje WHERE garaje_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, garajeId);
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
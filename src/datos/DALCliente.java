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

public class DALCliente {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static String insertarCliente(Cliente cliente) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();

            sql = "SELECT COUNT(*) FROM Cliente WHERE dni = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, cliente.getDni());
            rs = ps.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                return "El DNI ya está registrado para otro cliente.";
            }
            rs.close();
            ps.close();

            sql = "insert into Cliente(dni, nombre, direccion, telefono, sponsor_id) values (?, ?, ?, ?, ?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getTelefono());
            if (cliente.getSponsorId() != null) {
                ps.setInt(5, cliente.getSponsorId());
            } else {
                ps.setNull(5, java.sql.Types.INTEGER);
            }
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

    public static Cliente obtenerCliente(int clienteId) {
        Cliente cliente = null;
        try {
            cn = Conexion.realizarConexion();
            String sql = "select * from Cliente where cliente_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, clienteId);
            rs = ps.executeQuery();
            if(rs.next()) {
                cliente = new Cliente(
                    rs.getInt("cliente_id"),
                    rs.getString("dni"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getObject("sponsor_id") != null ? rs.getInt("sponsor_id") : null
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
        return cliente;
    }

    public static ArrayList<Cliente> listarClientes() {
        ArrayList<Cliente> clientes = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            st = cn.createStatement();
            String sql = "SELECT c.*, s.nombre AS sponsor_nombre " +
                         "FROM Cliente c " +
                         "LEFT JOIN Cliente s ON c.sponsor_id = s.cliente_id";
            rs = st.executeQuery(sql);
            while(rs.next()) {
                clientes.add(new Cliente(
                    rs.getInt("cliente_id"),
                    rs.getString("dni"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getObject("sponsor_id") != null ? rs.getInt("sponsor_id") : null,
                    rs.getString("sponsor_nombre") 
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
        return clientes;
    }

    public static String actualizarCliente(Cliente cliente) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "UPDATE Cliente SET dni = ?, nombre = ?, direccion = ?, telefono = ?, sponsor_id = ? WHERE cliente_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getTelefono());
            if (cliente.getSponsorId() != null) {
                ps.setInt(5, cliente.getSponsorId());
            } else {
                ps.setNull(5, java.sql.Types.INTEGER);
            }
            ps.setInt(6, cliente.getClienteId());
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

    public static String eliminarCliente(int clienteId) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "DELETE FROM Cliente WHERE cliente_id = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, clienteId);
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
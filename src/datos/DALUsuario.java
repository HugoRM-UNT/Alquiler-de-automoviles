/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

/**
 *
 * @author rebaz
 */

import entidades.Usuario;
import java.sql.*;

public class DALUsuario {
    public static Usuario obtenerUsuarioPorCredenciales(String username, String password) throws SQLException, ClassNotFoundException {
        Connection cn = Conexion.realizarConexion();
        String sql = "SELECT * FROM Usuario WHERE username = ? AND password = ?";
        PreparedStatement ps = cn.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();

        Usuario usuario = null;
        if (rs.next()) {
            usuario = new Usuario(
                rs.getInt("usuario_id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getInt("tipo_usuario"),
                rs.getObject("agencia_id") != null ? rs.getInt("agencia_id") : null
            );
        }
        rs.close();
        ps.close();
        cn.close();
        return usuario;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

/**
 *
 * @author rebaz
 */

import entidades.Usuario;
import datos.DALUsuario;

public class BLUsuario {
    public static Usuario login(String username, String password) {
        try {
            return DALUsuario.obtenerUsuarioPorCredenciales(username, password);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
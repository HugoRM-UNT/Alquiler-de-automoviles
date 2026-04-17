/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import datos.*;
import entidades.*;
import java.util.*;
import static javax.swing.JOptionPane.showMessageDialog;

/**
 *
 * @author rebaz
 */

public class BLAgencia {

    public static int insertarAgencia(String nombre, String direccion) {
        Agencia agencia;
        String mensaje;
        if(nombre.trim().length() > 0 && nombre.trim().length() <= 100 &&
           direccion.trim().length() > 0 && direccion.trim().length() <= 200) {
            agencia = new Agencia(0, nombre, direccion);
            mensaje = DALAgencia.insertarAgencia(agencia);
            if(mensaje == null) {
                showMessageDialog(null, "Registro insertado", "Resultado", 1);
                return 0;
            } else {
                showMessageDialog(null, mensaje, "Error", 0);
                return 1;
            }
        } else {
            showMessageDialog(null, "Datos no válidos", "Error", 0);
            return 2;
        }
    }
    public static boolean actualizarAgencia(Agencia agencia) {
        String mensaje = DALAgencia.actualizarAgencia(agencia);
        if (mensaje == null) {
            showMessageDialog(null, "Agencia actualizada correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static boolean eliminarAgencia(int agenciaId) {
        String mensaje = DALAgencia.eliminarAgencia(agenciaId);
        if (mensaje == null) {
            showMessageDialog(null, "Agencia eliminada correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static Agencia obtenerAgencia(int agenciaId) {
        return DALAgencia.obtenerAgencia(agenciaId);
    }

    public static ArrayList<Agencia> listarAgencias() {
        return DALAgencia.listarAgencias();
    }
}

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

public class BLGaraje {

    public static int insertarGaraje(String nombre, String ubicacion) {
        Garaje garaje;
        String mensaje;
        if(nombre.trim().length() > 0 && nombre.trim().length() <= 100 &&
           ubicacion.trim().length() > 0 && ubicacion.trim().length() <= 200) {
            garaje = new Garaje(0, nombre, ubicacion);
            mensaje = DALGaraje.insertarGaraje(garaje);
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
    public static boolean actualizarGaraje(Garaje garaje) {
        String mensaje = DALGaraje.actualizarGaraje(garaje);
        if (mensaje == null) {
            showMessageDialog(null, "Garaje actualizado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static boolean eliminarGaraje(int garajeId) {
        String mensaje = DALGaraje.eliminarGaraje(garajeId);
        if (mensaje == null) {
            showMessageDialog(null, "Garaje eliminado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }
    public static Garaje obtenerGaraje(int garajeId) {
        return DALGaraje.obtenerGaraje(garajeId);
    }

    public static ArrayList<Garaje> listarGarajes() {
        return DALGaraje.listarGarajes();
    }
}

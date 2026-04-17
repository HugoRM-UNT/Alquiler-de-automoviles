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

public class BLAutomovil {

    public static int insertarAutomovil(String placa, String modelo, String color, String marca, int garajeId, String estado) {
        Automovil automovil;
        String mensaje;
        if(placa.trim().length() > 0 && modelo.trim().length() > 0 && modelo.trim().length() <= 100) {
            automovil = new Automovil(placa, modelo, color, marca, garajeId, estado);
            mensaje = DALAutomovil.insertarAutomovil(automovil);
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
    public static boolean actualizarAutomovil(Automovil automovil) {
        String mensaje = DALAutomovil.actualizarAutomovil(automovil);
        if (mensaje == null) {
            showMessageDialog(null, "Automóvil actualizado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static boolean eliminarAutomovil(String placa) {
        String mensaje = DALAutomovil.eliminarAutomovil(placa);
        if (mensaje == null) {
            showMessageDialog(null, "Automóvil eliminado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }
    public static Automovil obtenerAutomovil(String placa) {
        return DALAutomovil.obtenerAutomovil(placa);
    }

    public static ArrayList<Automovil> listarAutomoviles() {
        return DALAutomovil.listarAutomoviles();
    }

    public static ArrayList<Automovil> listarAutomovilesPorGaraje(int garajeId) {
        return DALAutomovil.listarAutomovilesPorGaraje(garajeId);
    }

    public static void actualizarEstado(String placa, String nuevoEstado) {
        DALAutomovil.actualizarEstado(placa, nuevoEstado);
    }
}
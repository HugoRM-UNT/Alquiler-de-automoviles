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

public class BLReservaAutomovil {

    public static int insertarReservaAutomovil(int reservaId, String placa, double precioAlquiler, double litrosInicial) {
        ReservaAutomovil ra;
        String mensaje;
        if(reservaId > 0 && placa.trim().length() > 0 && precioAlquiler >= 0 && litrosInicial >= 0) {
            ra = new ReservaAutomovil(reservaId, placa, precioAlquiler, litrosInicial);
            mensaje = DALReservaAutomovil.insertarReservaAutomovil(ra);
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

    public static ArrayList<ReservaAutomovil> listarReservaAutomovilPorReserva(int reservaId) {
        return DALReservaAutomovil.listarReservaAutomovilPorReserva(reservaId);
    }

    public static String asignarAutomovilAReserva(ReservaAutomovil ra) {
        return DALReservaAutomovil.asignarAutomovilAReserva(ra);
    }
}
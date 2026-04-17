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

public class BLReserva {

    public static int insertarReserva(Reserva reserva) {
        if (reserva.getFechaFin().compareTo(reserva.getFechaInicio()) < 0) {
            showMessageDialog(null, "La fecha de fin no puede ser anterior a la fecha de inicio.", "Error", 0);
            return -1;
        }
        int reservaId = DALReserva.insertarReserva(reserva);
        if (reservaId > 0) {
            showMessageDialog(null, "Registro insertado", "Resultado", 1);
        } else {
            showMessageDialog(null, "No se pudo registrar la reserva.", "Error", 0);
        }
        return reservaId;
    }

    public static Reserva obtenerReserva(int reservaId) {
        return DALReserva.obtenerReserva(reservaId);
    }

    public static ArrayList<Reserva> listarReservas() {
        return DALReserva.listarReservas();
    }

    public static ArrayList<Reserva> listarReservasPorCliente(int clienteId) {
        return DALReserva.listarReservasPorCliente(clienteId);
    }

    public static boolean actualizarReserva(Reserva reserva) {
        String mensaje = DALReserva.actualizarReserva(reserva);
        if (mensaje == null) {
            showMessageDialog(null, "Reserva actualizada correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static boolean eliminarReserva(int reservaId) {
        String mensaje = DALReserva.eliminarReserva(reservaId);
        if (mensaje == null) {
            showMessageDialog(null, "Reserva eliminada correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }
}

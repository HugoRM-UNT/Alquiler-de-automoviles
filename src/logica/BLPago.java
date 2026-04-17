/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import entidades.*;
import entidades.Pago.TipoPago;
import datos.*;
import java.util.*;
import java.sql.Timestamp;
import java.io.IOException;
import com.itextpdf.text.DocumentException;
import static javax.swing.JOptionPane.showMessageDialog;

/**
 *
 * @author AndreRC
 */
public class BLPago {

    // Para la gui usa el metodo de procesarPagoconValidaciones
    // Los otros metodos son complementarios

    public static int insertarPago(int reservaId, double monto, Timestamp fechaPago, String metodoPago, String tipoPago) {
        // Validaciones
        if(reservaId <= 0) {
            showMessageDialog(null, "ID de reserva no válido", "Error", 0);
            return 1;
        }
        if(monto <= 0) {
            showMessageDialog(null, "El monto debe ser mayor a 0", "Error", 0);
            return 2;
        }
        if(fechaPago == null) {
            showMessageDialog(null, "La fecha de pago es requerida", "Error", 0);
            return 3;
        }
        if(metodoPago == null || metodoPago.trim().length() == 0 || metodoPago.trim().length() > 50) {
            showMessageDialog(null, "Método de pago no válido (máximo 50 caracteres)", "Error", 0);
            return 4;
        }
        if(tipoPago == null || tipoPago.trim().length() == 0) {
            showMessageDialog(null, "Tipo de pago es requerido", "Error", 0);
            return 5;
        }
        try {
            TipoPago.valueOf(tipoPago.toUpperCase());
        } catch(IllegalArgumentException ex) {
            showMessageDialog(null, "Tipo de pago no válido. Use: PARCIAL, TOTAL, ADELANTO", "Error", 0);
            return 6;
        }

        // Crear objeto pago
        Pago pago = new Pago();
        pago.setReservaid(reservaId);
        pago.setMonto(monto);
        pago.setFecha(fechaPago);
        pago.setMetodo(metodoPago.trim());
        pago.setTipoPago(TipoPago.valueOf(tipoPago.toUpperCase()));
        int idGenerado = DALPago.insertarPago(pago);

        if(idGenerado > 0) {
            showMessageDialog(null, "Pago registrado correctamente", "Resultado", 1);
            generarComprobante(pago, reservaId);
            return 0;
        } else {
            showMessageDialog(null, "Error al registrar el pago", "Error", 0);
            return 7;
        }
    }

    public static int generarComprobante(Pago pago, int reservaId) {
        try {

            ReservaAutomovil resauto = DALReservaAutomovil.obtenerReservaAutomovil(reservaId);
            String placa = resauto.getPlaca();

            Reserva reserva = DALReserva.obtenerReserva(reservaId);
            if(reserva == null) {
                showMessageDialog(null, "No se encontró la reserva", "Error", 0);
                return 1;
            }

            Cliente cliente = DALCliente.obtenerCliente(reserva.getClienteId());
            if(cliente == null) {
                showMessageDialog(null, "No se encontró el cliente", "Error", 0);
                return 2;
            }

            Automovil auto = DALAutomovil.obtenerAutomovil(placa);
            if(auto == null) {
                showMessageDialog(null, "No se encontró el automóvil", "Error", 0);
                return 3;
            }

            DALPago.generarComprobante(pago, auto, cliente, reserva);
            showMessageDialog(null, "Comprobante generado correctamente", "Resultado", 1);
            return 0;

        } catch(IOException | DocumentException ex) {
            showMessageDialog(null, "Error al generar comprobante: " + ex.getMessage(), "Error", 0);
            return 4;
        } catch(Exception ex) {
            showMessageDialog(null, "Error inesperado: " + ex.getMessage(), "Error", 0);
            return 5;
        }
    }

    public static ArrayList<Pago> obtenerPagosPorReserva(int reservaId) {
        if(reservaId <= 0) {
            showMessageDialog(null, "ID de reserva no válido", "Error", 0);
            return new ArrayList<>();
        }
        return DALPago.obtenerPagosPorReserva(reservaId);
    }

    public static double calcularMontoPendiente(int reservaId) {
        if(reservaId <= 0) {
            showMessageDialog(null, "ID de reserva no válido", "Error", 0);
            return 0.0;
        }
        return DALPago.calcularMontoPendiente(reservaId);
    }

    public static String validarEntregaVehiculo(int reservaId) {
        if(reservaId <= 0) {
            return "ID de reserva no válido";
        }
        return DALPago.validarEntregaVehiculo(reservaId);
    }

    // Usa este metodo para la gui
    public static int procesarPagoConValidaciones(int reservaId, double montoPago, String metodoPago) {
        Reserva reserva = DALReserva.obtenerReserva(reservaId);
        if(reserva == null) {
            showMessageDialog(null, "No se encontró la reserva", "Error", 0);
            return 1;
        }

        double montoPendiente = calcularMontoPendiente(reservaId);

        if(montoPago > montoPendiente) {
            showMessageDialog(null, String.format("El monto ingresado (S/ %.2f) excede el monto pendiente (S/ %.2f)",
                    montoPago, montoPendiente), "Error", 0);
            return 2;
        }

        String tipoPago;
        if(montoPago == montoPendiente) {
            tipoPago = "TOTAL";
        } else {
            tipoPago = "PARCIAL";
        }

        return insertarPago(reservaId, montoPago, new Timestamp(System.currentTimeMillis()), metodoPago, tipoPago);
    }

    public static Pago obtenerUltimoPagoPorReserva(int reservaId) {
        if(reservaId <= 0) {
            showMessageDialog(null, "ID de reserva no válido", "Error", 0);
            return null;
        }

        ArrayList<Pago> pagos = DALPago.obtenerPagosPorReserva(reservaId);
        if(!pagos.isEmpty()) {
            return pagos.get(pagos.size() - 1);
        }
        return null;
    }

    // Metodo de repuesto
    public static int insertarPagoConDetalleError(int reservaId, double monto, Timestamp fechaPago, String metodoPago, String tipoPago, String placa) {
        // Validaciones (iguales que antes)
        if(reservaId <= 0) {
            showMessageDialog(null, "ID de reserva no válido", "Error", 0);
            return 1;
        }
        if(monto <= 0) {
            showMessageDialog(null, "El monto debe ser mayor a 0", "Error", 0);
            return 2;
        }
        if(fechaPago == null) {
            showMessageDialog(null, "La fecha de pago es requerida", "Error", 0);
            return 3;
        }
        if(metodoPago == null || metodoPago.trim().length() == 0 || metodoPago.trim().length() > 50) {
            showMessageDialog(null, "Método de pago no válido (máximo 50 caracteres)", "Error", 0);
            return 4;
        }
        if(tipoPago == null || tipoPago.trim().length() == 0) {
            showMessageDialog(null, "Tipo de pago es requerido", "Error", 0);
            return 5;
        }
        try {
            TipoPago.valueOf(tipoPago.toUpperCase());
        } catch(IllegalArgumentException ex) {
            showMessageDialog(null, "Tipo de pago no válido. Use: PARCIAL, TOTAL, ADELANTO", "Error", 0);
            return 6;
        }

        // Crear objeto pago
        Pago pago = new Pago();
        pago.setReservaid(reservaId);
        pago.setMonto(monto);
        pago.setFecha(fechaPago);
        pago.setMetodo(metodoPago.trim());
        pago.setTipoPago(TipoPago.valueOf(tipoPago.toUpperCase()));

        String mensaje = DALPago.insertarPagoConMensaje(pago);

        if(mensaje != null && mensaje.contains("correctamente")) {
            showMessageDialog(null, mensaje, "Resultado", 1);
            generarComprobante(pago, reservaId);
            return 0;
        } else {
            showMessageDialog(null, mensaje != null ? mensaje : "Error desconocido al insertar pago", "Error", 0);
            return 7;
        }
    }
}
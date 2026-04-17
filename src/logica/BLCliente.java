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

public class BLCliente {

    public static int insertarCliente(String dni, String nombre, String direccion, String telefono, Integer sponsorId) {
        Cliente cliente;
        String mensaje;
        if(dni.trim().length() > 0 && nombre.trim().length() > 0 && nombre.trim().length() <= 100) {
            cliente = new Cliente(0, dni, nombre, direccion, telefono, sponsorId);
            mensaje = DALCliente.insertarCliente(cliente);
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
    public static boolean actualizarCliente(Cliente cliente) {
        String mensaje = DALCliente.actualizarCliente(cliente);
        if (mensaje == null) {
            showMessageDialog(null, "Cliente actualizado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }

    public static boolean eliminarCliente(int clienteId) {
        String mensaje = DALCliente.eliminarCliente(clienteId);
        if (mensaje == null) {
            showMessageDialog(null, "Cliente eliminado correctamente.", "Resultado", 1);
            return true;
        } else {
            showMessageDialog(null, mensaje, "Error", 0);
            return false;
        }
    }
    public static Cliente obtenerCliente(int clienteId) {
        return DALCliente.obtenerCliente(clienteId);
    }

    public static ArrayList<Cliente> listarClientes() {
        return DALCliente.listarClientes();
    }
}
package datos;

import com.itextpdf.text.Phrase;
import entidades.*;

import java.io.IOException;
import java.sql.*;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import static javax.swing.JOptionPane.showMessageDialog;

public class DALPago {
    private static Connection cn = null;
    private static Statement st = null;
    private static PreparedStatement ps = null;
    private static ResultSet rs = null;

    public static int insertarPago(Pago pago) {
        String mensaje = null, sql;
        int idGenerado = -1;
        try {
            cn = Conexion.realizarConexion();
            sql = "insert into Pago(reserva_id, monto, fecha_pago, metodo_pago, tipo_pago) values (?, ?, ?, ?, ?)";

            // CLAVE: Usar RETURN_GENERATED_KEYS para obtener el ID
            ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, pago.getReservaid());
            ps.setDouble(2, pago.getMonto());
            ps.setTimestamp(3, new java.sql.Timestamp(pago.getFecha().getTime()));
            ps.setString(4, pago.getMetodo());
            ps.setString(5, pago.getTipoPago().name());
            ps.executeUpdate();

            ResultSet generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                idGenerado = generatedKeys.getInt(1);
                pago.setId(idGenerado);
            }

        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
            showMessageDialog(null, "Error al insertar pago: " + mensaje, "Error", 0);
        } finally {
            try {
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return idGenerado;
    }

    public static String insertarPagoConMensaje(Pago pago) {
        String mensaje = null, sql;
        try {
            cn = Conexion.realizarConexion();
            sql = "insert into Pago(reserva_id, monto, fecha_pago, metodo_pago, tipo_pago) values (?, ?, ?, ?, ?)";
            ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, pago.getReservaid());
            ps.setDouble(2, pago.getMonto());
            ps.setTimestamp(3, new java.sql.Timestamp(pago.getFecha().getTime()));
            ps.setString(4, pago.getMetodo());
            ps.setString(5, pago.getTipoPago().name());
            ps.executeUpdate();

            // Obtener y asignar el ID generado
            ResultSet generatedKeys = ps.getGeneratedKeys();
            if (generatedKeys.next()) {
                pago.setId(generatedKeys.getInt(1));
                mensaje = "Pago insertado correctamente. ID: " + pago.getId();
            }

        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = ex.getMessage();
        } finally {
            try {
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                mensaje = ex.getMessage();
            }
        }
        return mensaje;
    }

    public static void generarComprobante(Pago pago, Automovil auto, Cliente cli, Reserva res) throws IOException, DocumentException {
        final DecimalFormat FORMATO_MONEDA = new DecimalFormat("#,##0.00");
        final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        final SimpleDateFormat FORMATO_FECHA_CORTA = new SimpleDateFormat("dd/MM/yyyy");
        Document documento = new Document();
        File carpetaComprobantes = new File("Comprobantes");
        if (!carpetaComprobantes.exists()) {
            carpetaComprobantes.mkdirs();
        }

        String nombreArchivo = "Comprobante_" + pago.getId() + ".pdf";
        String rutaCompleta = carpetaComprobantes.getPath() + File.separator + nombreArchivo;

        PdfWriter.getInstance(documento, new FileOutputStream(rutaCompleta));
        documento.open();
        documento.open();
        StringBuilder sb = new StringBuilder();

        sb.append("═══════════════════════════════════════════════════════════\n");
        sb.append("                     COMPROBANTE DE PAGO                     \n");
        sb.append("═══════════════════════════════════════════════════════════\n\n");

        sb.append("DATOS DEL COMPROBANTE:\n");
        sb.append("Nro. Comprobante: ").append(String.format("CP-%06d", pago.getId())).append("\n");
        sb.append("Fecha de Emisión : ").append(FORMATO_FECHA.format(new Timestamp(System.currentTimeMillis()))).append("\n");
        sb.append("Fecha de Pago     : ").append(FORMATO_FECHA.format(pago.getFecha())).append("\n\n");

        sb.append("DATOS DEL CLIENTE:\n");
        sb.append("Nombre          : ").append(cli.getNombre()).append(" ").append("\n");
        sb.append("Documento     : ").append(cli.getDni()).append("\n\n");

        sb.append("DATOS DE LA RESERVA:\n");
        sb.append("Nro. Reserva    : ").append(String.format("R-%06d", res.getReservaId())).append("\n");
        sb.append("Vehículo          : ").append(auto.getMarca()).append(" ").append(auto.getModelo()).append("\n");
        sb.append("Placa              : ").append(auto.getPlaca()).append("\n");
        sb.append("Fecha Inicio     : ").append(FORMATO_FECHA_CORTA.format(res.getFechaInicio())).append("\n");
        sb.append("Fecha Fin        : ").append(FORMATO_FECHA_CORTA.format(res.getFechaFin())).append("\n\n");

        sb.append("DETALLE DEL PAGO:\n");
        sb.append("Monto Total Reserva: S/ ").append(FORMATO_MONEDA.format(res.getPrecioTotal())).append("\n");
        sb.append("Monto de este Pago : S/ ").append(FORMATO_MONEDA.format(pago.getMonto())).append("\n");
        sb.append("Metodo de pago       : ").append(pago.getMetodo()).append("\n");
        sb.append("Tipo de Pago       : ").append(pago.getTipoPago().getDescripcion()).append("\n");
        if (!verificarPagoCompleto(pago.getReservaid())){
            sb.append("Monto Pendiente      : S/ ").append(FORMATO_MONEDA.format(calcularMontoPendiente(pago.getReservaid()))).append("\n\n");
        }

        sb.append("═══════════════════════════════════════════════════════════\n");
        sb.append("        Gracias por confiar en nuestros servicios          \n");
        sb.append("═══════════════════════════════════════════════════════════\n");

        Phrase p = new Phrase(sb.toString());
        documento.add(p);
        documento.close();
        Desktop.getDesktop().open(new File(rutaCompleta));
    }

    public static ArrayList<Pago> obtenerPagosPorReserva(int reservaId) {
        ArrayList<Pago> pagos = new ArrayList<>();
        try {
            cn = Conexion.realizarConexion();
            String sql = "SELECT * FROM Pago WHERE reserva_id = ? ORDER BY fecha_pago ASC";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();

            while(rs.next()) {
                Pago pago = new Pago();
                pago.setId(rs.getInt("pago_id"));
                pago.setReservaid(rs.getInt("reserva_id"));
                pago.setMonto(rs.getDouble("monto"));
                pago.setFecha(rs.getTimestamp("fecha_pago"));
                pago.setMetodo(rs.getString("metodo_pago"));

                String tipoPagoStr = rs.getString("tipo_pago");
                if (tipoPagoStr != null) {
                    pago.setTipoPago(Pago.TipoPago.valueOf(tipoPagoStr));
                } else {
                    pago.setTipoPago(Pago.TipoPago.PARCIAL);
                }

                pagos.add(pago);
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error", 0);
        } finally {
            try {
                if(rs != null) rs.close();
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return pagos;
    }

    public static boolean verificarPagoCompleto(int reservaId) {
        boolean pagoCompleto = false;
        try {
            cn = Conexion.realizarConexion();
            String sql = "SELECT verificar_pago_completo(?) as pago_completo";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();

            if(rs.next()) {
                pagoCompleto = rs.getBoolean("pago_completo");
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error al verificar pago", 0);
        } finally {
            try {
                if(rs != null) rs.close();
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return pagoCompleto;
    }

    public static double calcularMontoPendiente(int reservaId) {
        double montoPendiente = 0.0;
        try {
            cn = Conexion.realizarConexion();
            String sql = """
            SELECT 
                r.precio_total - COALESCE(SUM(p.monto), 0) AS monto_pendiente
            FROM Reserva r
            LEFT JOIN Pago p ON r.reserva_id = p.reserva_id
            WHERE r.reserva_id = ?
            GROUP BY r.reserva_id, r.precio_total
        """;
            ps = cn.prepareStatement(sql);
            ps.setInt(1, reservaId);
            rs = ps.executeQuery();

            if(rs.next()) {
                montoPendiente = rs.getDouble("monto_pendiente");
                montoPendiente = Math.max(0, montoPendiente);
            }
        } catch(ClassNotFoundException | SQLException ex) {
            showMessageDialog(null, ex.getMessage(), "Error al calcular monto pendiente", 0);
        } finally {
            try {
                if(rs != null) rs.close();
                if(ps != null) ps.close();
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return montoPendiente;
    }

    public static String validarEntregaVehiculo(int reservaId) {
        String mensaje = "";
        try {
            cn = Conexion.realizarConexion();
            CallableStatement cs = cn.prepareCall("{CALL validar_entrega_vehiculo(?, ?, ?)}");
            cs.setInt(1, reservaId);
            cs.registerOutParameter(2, java.sql.Types.BOOLEAN);
            cs.registerOutParameter(3, java.sql.Types.VARCHAR);

            cs.execute();
            boolean puedeEntregar = cs.getBoolean(2);
            mensaje = cs.getString(3);

            if (!puedeEntregar) {
                double montoPendiente = calcularMontoPendiente(reservaId);
                mensaje += String.format(" Monto pendiente: S/ %.2f", montoPendiente);
            }

        } catch(ClassNotFoundException | SQLException ex) {
            mensaje = "Error al validar entrega: " + ex.getMessage();
        } finally {
            try {
                if(cn != null) cn.close();
            } catch(SQLException ex) {
                showMessageDialog(null, ex.getMessage(), "Error", 0);
            }
        }
        return mensaje;
    }
}
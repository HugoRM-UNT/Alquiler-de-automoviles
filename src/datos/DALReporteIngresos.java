/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Calendar;
import javax.swing.JOptionPane;

/**
 *
 * @author Kevin Alva
 */
public class DALReporteIngresos {
    private static Connection cn = null;
    private static CallableStatement cs = null;
    private static ResultSet rs = null;

    // Nuevo método principal que recibe mes y año como parámetros clave
    public static void generarReporteIngresosPorMes(int mes, int anio, Integer agenciaId) throws IOException {
        final DecimalFormat FORMATO_MONEDA = new DecimalFormat("#,##0.00");
        final SimpleDateFormat FORMATO_FECHA_COMPLETA = new SimpleDateFormat("dd/MM/yyyy");
        final String[] NOMBRES_MESES = {
                "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        try {
            cn = Conexion.realizarConexion();
            String sql = "{CALL sp_reporte_ingresos(?, ?)}";
            cs = cn.prepareCall(sql);
            cs.setInt(1, mes);
            cs.setInt(2, anio);

            rs = cs.executeQuery();

            Map<String, Double> datosReporte = new HashMap<>();
            Map<String, Integer> agenciaIds = new HashMap<>();
            double totalMes = 0;
            String nombreMes = NOMBRES_MESES[mes - 1];

            while (rs.next()) {
                int agenciaIdDB = rs.getInt("agencia_id");
                String agencia = rs.getString("agencia");
                double total = rs.getDouble("total_ingresos");
                if (agenciaId != null && agenciaId != agenciaIdDB) {
                    continue;
                }
                datosReporte.put(agencia, total);
                agenciaIds.put(agencia, agenciaIdDB);
                totalMes += total;
            }

            if (datosReporte.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "No se encontraron datos para " + nombreMes + " de " + anio +
                                (agenciaId != null ? " y la agencia especificada" : ""),
                        "Sin datos", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            File carpetaReportes = new File("Reportes");
            if (!carpetaReportes.exists()) {
                boolean creado = carpetaReportes.mkdirs();
                if (!creado) {
                    carpetaReportes = new File(System.getProperty("java.io.tmpdir") + File.separator + "RentCarReportes");
                    carpetaReportes.mkdirs();
                }
            }
            SimpleDateFormat formatoArchivo = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String nombreArchivo = "Reporte_Ingresos_" + nombreMes + "_" + anio + "_" +
                    formatoArchivo.format(new java.util.Date()) +
                    (agenciaId != null ? "_Ag" + agenciaId : "") +
                    ".pdf";

            String rutaCompleta = carpetaReportes.getAbsolutePath() + File.separator + nombreArchivo;

            Document documento = new Document();
            PdfWriter.getInstance(documento, new FileOutputStream(rutaCompleta));
            documento.open();

            Paragraph titulo = new Paragraph("REPORTE DE INGRESOS - " + nombreMes.toUpperCase() + " " + anio + "\n\n",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, Font.BOLD));
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            Paragraph info = new Paragraph();
            info.setFont(FontFactory.getFont(FontFactory.HELVETICA, 12));
            info.add("Fecha de generación: " + FORMATO_FECHA_COMPLETA.format(new java.util.Date()) + "\n");
            info.add("Período: " + nombreMes + " " + anio + "\n");
            info.add("Fuente: Pagos efectuados en el mes\n");

            if (agenciaId != null) {
                String nombreAgencia = obtenerNombreAgenciaPorId(agenciaId);
                info.add("Agencia: " + nombreAgencia + "\n");
            } else {
                info.add("Todas las agencias\n");
            }

            info.add("Total de agencias con ingresos: " + datosReporte.size() + "\n\n");
            documento.add(info);

            PdfPTable tabla = new PdfPTable(2);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10f);
            tabla.setSpacingAfter(10f);
            tabla.setWidths(new float[]{4f, 2f});

            // Headers
            Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Font.BOLD);
            tabla.addCell(new Phrase("Agencia", fontHeader));
            tabla.addCell(new Phrase("Ingresos del Mes (S/)", fontHeader));

            // Datos ordenados por nombre de agencia
            Font fontData = FontFactory.getFont(FontFactory.HELVETICA, 11);
            datosReporte.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(entry -> {
                        String agencia = entry.getKey();
                        double total = entry.getValue();

                        tabla.addCell(new Phrase(agencia, fontData));
                        tabla.addCell(new Phrase(FORMATO_MONEDA.format(total), fontData));
                    });

            documento.add(tabla);

            // Total del mes
            Paragraph total = new Paragraph("\nTotal del Mes de " + nombreMes + ": S/ " + FORMATO_MONEDA.format(totalMes),
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, Font.BOLD));
            total.setAlignment(Element.ALIGN_CENTER);
            documento.add(total);

            // Agregar estadísticas adicionales
            Paragraph estadisticas = new Paragraph("\n--- ESTADÍSTICAS DEL MES ---\n",
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Font.BOLD));
            estadisticas.setAlignment(Element.ALIGN_CENTER);
            documento.add(estadisticas);

            if (!datosReporte.isEmpty()) {
                double promedioPorAgencia = totalMes / datosReporte.size();
                double mayorIngreso = datosReporte.values().stream().mapToDouble(Double::doubleValue).max().orElse(0);
                double menorIngreso = datosReporte.values().stream().mapToDouble(Double::doubleValue).min().orElse(0);

                String agenciaMayorIngreso = datosReporte.entrySet().stream()
                        .filter(entry -> entry.getValue().equals(mayorIngreso))
                        .map(Map.Entry::getKey)
                        .findFirst().orElse("N/A");

                Paragraph stats = new Paragraph();
                stats.setFont(FontFactory.getFont(FontFactory.HELVETICA, 10));
                stats.add("Promedio por agencia: S/ " + FORMATO_MONEDA.format(promedioPorAgencia) + "\n");
                stats.add("Mayor ingreso: S/ " + FORMATO_MONEDA.format(mayorIngreso) + " (" + agenciaMayorIngreso + ")\n");
                stats.add("Menor ingreso: S/ " + FORMATO_MONEDA.format(menorIngreso) + "\n");
                stats.setAlignment(Element.ALIGN_CENTER);
                documento.add(stats);
            }

            documento.close();

            // Mostrar información del archivo generado
            JOptionPane.showMessageDialog(null,
                    "Reporte de " + nombreMes + " " + anio + " generado exitosamente en:\n" + rutaCompleta,
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // Intentar abrir el archivo
            try {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(new File(rutaCompleta));
                } else {
                    JOptionPane.showMessageDialog(null,
                            "No se puede abrir automáticamente. Archivo guardado en:\n" + rutaCompleta,
                            "Archivo Guardado", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null,
                        "Reporte generado pero no se pudo abrir automáticamente.\nArchivo guardado en:\n" + rutaCompleta,
                        "Archivo Guardado", JOptionPane.WARNING_MESSAGE);
            }

        } catch (ClassNotFoundException | SQLException | DocumentException | IOException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al generar el reporte: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (cs != null) cs.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static void generarReporteIngresosMesActual(Integer agenciaId) throws IOException {
        Calendar cal = Calendar.getInstance();
        int mesActual = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH es 0-based
        int anioActual = cal.get(Calendar.YEAR);
        generarReporteIngresosPorMes(mesActual, anioActual, agenciaId);
    }

    public static void generarReporteIngresosMesAnterior(Integer agenciaId) throws IOException {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -1); // Restar un mes
        int mesAnterior = cal.get(Calendar.MONTH) + 1;
        int anio = cal.get(Calendar.YEAR);
        generarReporteIngresosPorMes(mesAnterior, anio, agenciaId);
    }

    private static String obtenerNombreAgenciaPorId(int agenciaId) throws SQLException, ClassNotFoundException {
        String nombre = "Agencia " + agenciaId;
        Connection cnLocal = null;
        PreparedStatement psLocal = null;
        ResultSet rsLocal = null;

        try {
            cnLocal = Conexion.realizarConexion();
            String sql = "SELECT nombre FROM Agencia WHERE agencia_id = ?";
            psLocal = cnLocal.prepareStatement(sql);
            psLocal.setInt(1, agenciaId);
            rsLocal = psLocal.executeQuery();

            if (rsLocal.next()) {
                nombre = rsLocal.getString("nombre");
            }
        } finally {
            if (rsLocal != null) rsLocal.close();
            if (psLocal != null) psLocal.close();
            if (cnLocal != null) cnLocal.close();
        }
        return nombre;
    }

    // Métodos de compatibilidad (deprecated)
    @Deprecated
    public static void generarReporteIngresos(int anio, Integer agenciaId) throws IOException {
        // Para mantener compatibilidad, generar reporte del año completo mes por mes
        JOptionPane.showMessageDialog(null,
                "Método deprecated. Use generarReporteIngresosPorMes(mes, anio, agenciaId)",
                "Advertencia", JOptionPane.WARNING_MESSAGE);

        // Generar reporte del mes actual como alternativa
        generarReporteIngresosMesActual(agenciaId);
    }

    @Deprecated
    public static void generarReporteIngresos(Date fechaInicio, Date fechaFin, Integer agenciaId) throws IOException {
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaInicio);
        int mes = cal.get(Calendar.MONTH) + 1;
        int anio = cal.get(Calendar.YEAR);

        generarReporteIngresosPorMes(mes, anio, agenciaId);
    }

    public static void verificarDatosPagosPorMes(int mes, int anio) {
        Connection cnLocal = null;
        PreparedStatement psLocal = null;
        ResultSet rsLocal = null;
        final String[] NOMBRES_MESES = {
                "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        try {
            cnLocal = Conexion.realizarConexion();
            String sql = "SELECT COUNT(*) as total_pagos, " +
                    "COUNT(CASE WHEN monto IS NOT NULL THEN 1 END) as pagos_validos, " +
                    "SUM(CASE WHEN monto IS NOT NULL THEN monto ELSE 0 END) as suma_total " +
                    "FROM Pago WHERE MONTH(fecha_pago) = ? AND YEAR(fecha_pago) = ?";
            psLocal = cnLocal.prepareStatement(sql);
            psLocal.setInt(1, mes);
            psLocal.setInt(2, anio);
            rsLocal = psLocal.executeQuery();

            if (rsLocal.next()) {
                int totalPagos = rsLocal.getInt("total_pagos");
                int pagosValidos = rsLocal.getInt("pagos_validos");
                double sumaTotal = rsLocal.getDouble("suma_total");

                System.out.println("=== VERIFICACIÓN DE PAGOS " + NOMBRES_MESES[mes-1] + " " + anio + " ===");
                System.out.println("Total de registros de pagos: " + totalPagos);
                System.out.println("Pagos con montos válidos: " + pagosValidos);
                System.out.println("Suma total de pagos: S/ " + sumaTotal);
                System.out.println("Pagos con monto NULL: " + (totalPagos - pagosValidos));
            }
        } catch (Exception ex) {
            System.err.println("Error verificando datos: " + ex.getMessage());
        } finally {
            try {
                if (rsLocal != null) rsLocal.close();
                if (psLocal != null) psLocal.close();
                if (cnLocal != null) cnLocal.close();
            } catch (SQLException ex) {
                System.err.println("Error cerrando conexiones: " + ex.getMessage());
            }
        }
    }
}
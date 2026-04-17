/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import datos.DALReporteHistorialCombustible;
import entidades.HistorialCombustible;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
/**
 *
 * @author Kevin Alva
 */
public class BLReporteHistorialCombustible {
    public static void generarReporteConsumo(String placa) {
        try {
            ArrayList<HistorialCombustible> lista = DALReporteHistorialCombustible.obtenerHistorialPorPlaca(placa);
            if (lista.isEmpty()) {
                throw new Exception("No hay datos para la placa ingresada.");
            }

            Document doc = new Document();
            File carpeta = new File("Reportes");
            if (!carpeta.exists()) carpeta.mkdirs();

            String ruta = "Reportes/HistorialCombustible_" + placa + ".pdf";
            PdfWriter.getInstance(doc, new FileOutputStream(ruta));
            doc.open();

            doc.add(new Paragraph("HISTORIAL DE CONSUMO DE COMBUSTIBLE"));
            doc.add(new Paragraph("Placa: " + placa));
            doc.add(new Paragraph("Fecha de Generación: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new java.util.Date())));
            doc.add(new Paragraph(" ")); // espacio

            PdfPTable tabla = new PdfPTable(6);
            tabla.setWidthPercentage(100);
            tabla.addCell("Reserva ID");
            tabla.addCell("Fec. Inicio");
            tabla.addCell("Fec. Fin");
            tabla.addCell("Litros Inicial");
            tabla.addCell("Litros Final");
            tabla.addCell("Consumo (L)");

            for (HistorialCombustible h : lista) {
                tabla.addCell(String.valueOf(h.getReservaId()));
                tabla.addCell(new SimpleDateFormat("dd/MM/yyyy").format(h.getFechaInicio()));
                tabla.addCell(new SimpleDateFormat("dd/MM/yyyy").format(h.getFechaFin()));
                tabla.addCell(String.format("%.2f", h.getLitrosInicial()));
                tabla.addCell(String.format("%.2f", h.getLitrosFinal()));
                tabla.addCell(String.format("%.2f", h.getConsumoEstimado()));
            }

            doc.add(tabla);
            doc.close();

            Desktop.getDesktop().open(new File(ruta));

        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error al generar PDF: " + ex.getMessage());
        }
    }
}

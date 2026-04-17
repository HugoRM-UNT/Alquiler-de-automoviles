/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import datos.DALReporteIngresos;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.time.YearMonth;
import java.util.Calendar;
import static javax.swing.JOptionPane.showMessageDialog;

/**
 *
 * @author Kevin Alva
 */
public class BLReporteIngresos {
    private static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy");
    private static final String[] NOMBRES_MESES = {
            "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
    };

    /**
     * Método principal para generar reportes por mes específico
     * @param mes Mes (1-12)
     * @param anio Año (ej:4 202)
     * @param agenciaId ID de la agencia (null para todas)
     * @return Código de resultado (0 = éxito)
     */
    public static int generarReporteIngresosPorMes(int mes, int anio, Integer agenciaId) {
        try {
            // Validar mes
            if (mes < 1 || mes > 12) {
                showMessageDialog(null, "El mes debe estar entre 1 y 12", "Error", 0);
                return 1;
            }

            // Validar año
            int anioActual = Year.now().getValue();
            if (anio < 2000 || anio > anioActual + 1) {
                showMessageDialog(null, "El año debe estar entre 2000 y " + (anioActual + 1), "Error", 0);
                return 2;
            }

            // Validar que el mes/año no sea futuro
            YearMonth fechaReporte = YearMonth.of(anio, mes);
            YearMonth fechaActual = YearMonth.now();

            if (fechaReporte.isAfter(fechaActual)) {
                showMessageDialog(null,
                        "No se puede generar reporte para " + NOMBRES_MESES[mes-1] + " " + anio +
                                " (fecha futura)", "Error", 0);
                return 3;
            }

            // Validar agencia si se especifica
            if (!validarAgencia(agenciaId)) {
                return 4;
            }

            // Generar reporte
            DALReporteIngresos.generarReporteIngresosPorMes(mes, anio, agenciaId);
            return 0; // Éxito

        } catch (Exception ex) {
            showMessageDialog(null, "Error al generar reporte: " + ex.getMessage(), "Error", 0);
            return 5;
        }
    }

    /**
     * Sobrecarga que acepta strings para mes y año
     */
    public static int generarReporteIngresosPorMes(String mesStr, String anioStr, Integer agenciaId) {
        try {
            if (mesStr == null || mesStr.trim().isEmpty() || anioStr == null || anioStr.trim().isEmpty()) {
                showMessageDialog(null, "El mes y año son requeridos", "Error", 0);
                return 1;
            }

            int mes, anio;

            // Validar formato del mes
            try {
                mes = Integer.parseInt(mesStr.trim());
            } catch (NumberFormatException ex) {
                showMessageDialog(null, "El mes debe ser un número entre 1 y 12", "Error", 0);
                return 2;
            }

            // Validar formato del año
            if (!anioStr.matches("\\d{4}")) {
                showMessageDialog(null, "El año debe tener 4 dígitos", "Error", 0);
                return 3;
            }

            try {
                anio = Integer.parseInt(anioStr.trim());
            } catch (NumberFormatException ex) {
                showMessageDialog(null, "El año debe ser un número válido", "Error", 0);
                return 4;
            }

            return generarReporteIngresosPorMes(mes, anio, agenciaId);

        } catch (Exception ex) {
            showMessageDialog(null, "Error al procesar parámetros: " + ex.getMessage(), "Error", 0);
            return 5;
        }
    }

    /**
     * Sobrecarga que acepta int para mes y String para año
     * @param mes Mes (1-12)
     * @param anioStr Año como String (ej: "2024")
     * @param agenciaId ID de la agencia (null para todas)
     * @return Código de resultado (0 = éxito)
     */
    public static int generarReporteIngresosPorMes(int mes, String anioStr, Integer agenciaId) {
        try {
            if (anioStr == null || anioStr.trim().isEmpty()) {
                showMessageDialog(null, "El año es requerido", "Error", 0);
                return 1;
            }

            // Validar formato del año
            if (!anioStr.matches("\\d{4}")) {
                showMessageDialog(null, "El año debe tener 4 dígitos", "Error", 0);
                return 2;
            }

            int anio;
            try {
                anio = Integer.parseInt(anioStr.trim());
            } catch (NumberFormatException ex) {
                showMessageDialog(null, "El año debe ser un número válido", "Error", 0);
                return 3;
            }

            return generarReporteIngresosPorMes(mes, anio, agenciaId);

        } catch (Exception ex) {
            showMessageDialog(null, "Error al procesar parámetros: " + ex.getMessage(), "Error", 0);
            return 4;
        }
    }

    /**
     * Generar reporte del mes actual
     */
    public static int generarReporteIngresosMesActual(Integer agenciaId) {
        try {
            if (!validarAgencia(agenciaId)) {
                return 1;
            }

            DALReporteIngresos.generarReporteIngresosMesActual(agenciaId);
            return 0;

        } catch (Exception ex) {
            showMessageDialog(null, "Error al generar reporte del mes actual: " + ex.getMessage(), "Error", 0);
            return 2;
        }
    }

    public static int generarReporteIngresosMesAnterior(Integer agenciaId) {
        try {
            if (!validarAgencia(agenciaId)) {
                return 1;
            }

            DALReporteIngresos.generarReporteIngresosMesAnterior(agenciaId);
            return 0;

        } catch (Exception ex) {
            showMessageDialog(null, "Error al generar reporte del mes anterior: " + ex.getMessage(), "Error", 0);
            return 2;
        }
    }

    public static int generarReporteIngresosPorNombreMes(String nombreMes, int anio, Integer agenciaId) {
        try {
            if (nombreMes == null || nombreMes.trim().isEmpty()) {
                showMessageDialog(null, "El nombre del mes es requerido", "Error", 0);
                return 1;
            }

            // Buscar el mes por nombre (case insensitive)
            int mes = -1;
            String nombreMesLower = nombreMes.toLowerCase().trim();

            for (int i = 0; i < NOMBRES_MESES.length; i++) {
                if (NOMBRES_MESES[i].toLowerCase().equals(nombreMesLower)) {
                    mes = i + 1;
                    break;
                }
            }

            if (mes == -1) {
                showMessageDialog(null, "Nombre de mes inválido. Use: " +
                        String.join(", ", NOMBRES_MESES), "Error", 0);
                return 2;
            }

            return generarReporteIngresosPorMes(mes, anio, agenciaId);

        } catch (Exception ex) {
            showMessageDialog(null, "Error al procesar nombre del mes: " + ex.getMessage(), "Error", 0);
            return 3;
        }
    }

    /**
     * Generar reporte por fecha específica (extrae mes y año de la fecha)
     */
    public static int generarReporteIngresosPorFecha(String fechaStr, Integer agenciaId) {
        try {
            if (fechaStr == null || fechaStr.trim().isEmpty()) {
                showMessageDialog(null, "La fecha es requerida", "Error", 0);
                return 1;
            }

            Date fecha = new Date(FORMATO_FECHA.parse(fechaStr).getTime());
            Calendar cal = Calendar.getInstance();
            cal.setTime(fecha);

            int mes = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH es 0-based
            int anio = cal.get(Calendar.YEAR);

            return generarReporteIngresosPorMes(mes, anio, agenciaId);

        } catch (ParseException ex) {
            showMessageDialog(null, "Formato de fecha inválido. Use dd/MM/yyyy", "Error", 0);
            return 2;
        } catch (Exception ex) {
            showMessageDialog(null, "Error al procesar fecha: " + ex.getMessage(), "Error", 0);
            return 3;
        }
    }

    /**
     * Método de conveniencia para obtener el número del mes por nombre
     */
    public static int obtenerNumeroMes(String nombreMes) {
        if (nombreMes == null || nombreMes.trim().isEmpty()) {
            return -1;
        }

        String nombreMesLower = nombreMes.toLowerCase().trim();
        for (int i = 0; i < NOMBRES_MESES.length; i++) {
            if (NOMBRES_MESES[i].toLowerCase().equals(nombreMesLower)) {
                return i + 1;
            }
        }
        return -1;
    }


    public static String obtenerNombreMes(int numeroMes) {
        if (numeroMes < 1 || numeroMes > 12) {
            return "Mes inválido";
        }
        return NOMBRES_MESES[numeroMes - 1];
    }

    /**
     * Validar si una agencia existe
     */
    public static boolean validarAgencia(Integer agenciaId) {
        if (agenciaId == null) {
            return true; // null significa todas las agencias
        }

        if (agenciaId <= 0) {
            showMessageDialog(null, "El ID de la agencia debe ser un número positivo", "Error", 0);
            return false;
        }

        return true;
    }

    /**
     * Verificar si un mes/año tiene datos
     */
    public static boolean verificarDatosDisponibles(int mes, int anio) {
        try {
            // Este método podría hacer una consulta rápida para verificar si hay datos
            // Por ahora solo validamos que la fecha no sea futura
            YearMonth fechaReporte = YearMonth.of(anio, mes);
            YearMonth fechaActual = YearMonth.now();

            return !fechaReporte.isAfter(fechaActual);

        } catch (Exception ex) {
            return false;
        }
    }


}
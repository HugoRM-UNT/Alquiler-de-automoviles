/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import entidades.HistorialCombustible;
import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Kevin Alva
 */
public class DALReporteHistorialCombustible {
     public static ArrayList<HistorialCombustible> obtenerHistorialPorPlaca(String placa) {
        ArrayList<HistorialCombustible> lista = new ArrayList<>();
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cn = Conexion.realizarConexion();
            cs = cn.prepareCall("{CALL sp_historial_consumo_combustible(?)}");
            cs.setString(1, placa);
            rs = cs.executeQuery();

            while (rs.next()) {
                HistorialCombustible hc = new HistorialCombustible();
                hc.setReservaId(rs.getInt("reserva_id"));
                hc.setPlaca(rs.getString("placa"));
                hc.setFechaInicio(rs.getDate("fecha_inicio"));
                hc.setFechaFin(rs.getDate("fecha_fin"));
                hc.setLitrosInicial(rs.getDouble("litros_inicial"));
                hc.setLitrosFinal(rs.getDouble("litros_final"));
                hc.setConsumoEstimado(rs.getDouble("consumo_estimado"));
                lista.add(hc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (cs != null) cs.close();
                if (cn != null) cn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return lista;
    }
}

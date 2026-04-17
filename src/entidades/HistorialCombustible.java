/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Date;
/**
 *
 * @author Kevin Alva
 */
public class HistorialCombustible {
    private int reservaId;
    private String placa;
    private Date fechaInicio;
    private Date fechaFin;
    private double litrosInicial;
    private double litrosFinal;
    private double consumoEstimado;

    // Getters y Setters
    public int getReservaId() { return reservaId; }
    public void setReservaId(int reservaId) { this.reservaId = reservaId; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public double getLitrosInicial() { return litrosInicial; }
    public void setLitrosInicial(double litrosInicial) { this.litrosInicial = litrosInicial; }

    public double getLitrosFinal() { return litrosFinal; }
    public void setLitrosFinal(double litrosFinal) { this.litrosFinal = litrosFinal; }

    public double getConsumoEstimado() { return consumoEstimado; }
    public void setConsumoEstimado(double consumoEstimado) { this.consumoEstimado = consumoEstimado; }
}

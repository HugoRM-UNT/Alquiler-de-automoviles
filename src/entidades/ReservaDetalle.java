/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entidades;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 *
 * @author rebaz
 */
public class ReservaDetalle {
    private int reservaId;
    private String nombreCliente;
    private Timestamp fechaInicio;
    private Timestamp fechaFin;
    private BigDecimal precioTotal;
    private boolean entregado;
    private String placa;
    private String modelo;
    private BigDecimal precioAlquiler;
    private BigDecimal litrosInicial;

    public ReservaDetalle(int reservaId, String nombreCliente, Timestamp fechaInicio,
                          Timestamp fechaFin, BigDecimal precioTotal, boolean entregado,
                          String placa, String modelo, BigDecimal precioAlquiler, BigDecimal litrosInicial) {
        this.reservaId = reservaId;
        this.nombreCliente = nombreCliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioTotal = precioTotal;
        this.entregado = entregado;
        this.placa = placa;
        this.modelo = modelo;
        this.precioAlquiler = precioAlquiler;
        this.litrosInicial = litrosInicial;
    }

    // Getters y setters
    public int getReservaId() { return reservaId; }
    public void setReservaId(int reservaId) { this.reservaId = reservaId; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public Timestamp getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Timestamp fechaInicio) { this.fechaInicio = fechaInicio; }

    public Timestamp getFechaFin() { return fechaFin; }
    public void setFechaFin(Timestamp fechaFin) { this.fechaFin = fechaFin; }

    public BigDecimal getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(BigDecimal precioTotal) { this.precioTotal = precioTotal; }

    public boolean isEntregado() { return entregado; }
    public void setEntregado(boolean entregado) { this.entregado = entregado; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public BigDecimal getPrecioAlquiler() { return precioAlquiler; }
    public void setPrecioAlquiler(BigDecimal precioAlquiler) { this.precioAlquiler = precioAlquiler; }

    public BigDecimal getLitrosInicial() { return litrosInicial; }
    public void setLitrosInicial(BigDecimal litrosInicial) { this.litrosInicial = litrosInicial; }
}

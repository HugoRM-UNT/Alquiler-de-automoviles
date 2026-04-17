/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;
import java.util.Date;

/**
 *
 * @author rebaz
 */


public class Reserva {
    private int reservaId;
    private int clienteId;
    private int agenciaId;
    private Date fechaInicio;
    private Date fechaFin;
    private double precioTotal;
    private boolean entregado;

    public Reserva() {
        this(0, 0, 0, new Date(), new Date(), 0.0, false);
    }

    public Reserva(int clienteId, int agenciaId, Date fechaInicio, Date fechaFin, double precioTotal, boolean entregado) {
        this.clienteId = clienteId;
        this.agenciaId = agenciaId;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioTotal = precioTotal;
        this.entregado = entregado;
    }

    public Reserva(int reservaId, int clienteId, int agenciaId, Date fechaInicio, Date fechaFin, double precioTotal, boolean entregado) {
        this.reservaId = reservaId;
        this.clienteId = clienteId;
        this.agenciaId = agenciaId;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioTotal = precioTotal;
        this.entregado = entregado;
    }

    public int getReservaId() { return reservaId; }
    public void setReservaId(int reservaId) { this.reservaId = reservaId; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public int getAgenciaId() { return agenciaId; }
    public void setAgenciaId(int agenciaId) { this.agenciaId = agenciaId; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }

    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }

    public boolean isEntregado() { return entregado; }
    public void setEntregado(boolean entregado) { this.entregado = entregado; }
}

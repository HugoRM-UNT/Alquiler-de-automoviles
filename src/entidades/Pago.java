/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.sql.Timestamp;

/**
 *
 * @author AndreRC
 */

public class Pago {
    private int id;
    private int reservaid;
    private double monto;
    private TipoPago tipoPago;
    private Timestamp fecha;
    private String metodo;


    public enum TipoPago {
        PARCIAL("Parcial"),
        TOTAL("Total");

        private final String descripcion;

        TipoPago(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public Pago() {
        this.tipoPago = TipoPago.PARCIAL;
    }

    public Pago(int reservaid, double monto, Timestamp fecha, String metodo, TipoPago tipoPago) {
        this.reservaid = reservaid;
        this.monto = monto;
        this.fecha = fecha;
        this.metodo = metodo;
        this.tipoPago = tipoPago;
    }

    public Pago(int id, int reservaid, double monto, Timestamp fecha, String metodo, TipoPago tipoPago, String observaciones) {
        this.id = id;
        this.reservaid = reservaid;
        this.monto = monto;
        this.fecha = fecha;
        this.metodo = metodo;
        this.tipoPago = tipoPago;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getReservaid() { return reservaid; }
    public void setReservaid(int reservaid) { this.reservaid = reservaid;     }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public Timestamp getFecha() { return fecha; }
    public void setFecha(Timestamp fecha) { this.fecha = fecha; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public TipoPago getTipoPago() { return tipoPago; }
    public void setTipoPago(TipoPago tipoPago) { this.tipoPago = tipoPago; }

    public boolean esPagoTotal() { return this.tipoPago == TipoPago.TOTAL; }
    public boolean esPagoParcial() { return this.tipoPago == TipoPago.PARCIAL; }

}

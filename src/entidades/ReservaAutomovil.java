/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author rebaz
 */

public class ReservaAutomovil {
    private int reservaId;
    private String placa;
    private double precioAlquiler;
    private double litrosInicial;
    private double litrosFinal;

    public ReservaAutomovil() {
        this(0, "ND", 0.0, 0.0,0.0);
    }

    public ReservaAutomovil(int reservaId, String placa, double precioAlquiler, double litrosInicial, double litrosFinal) {
        this.reservaId = reservaId;
        this.placa = placa;
        this.precioAlquiler = precioAlquiler;
        this.litrosInicial = litrosInicial;
        this.litrosFinal = litrosFinal;
    }

    public ReservaAutomovil(int reservaId, String placa, double precioAlquiler, double litrosInicial) {
        this.reservaId = reservaId;
        this.placa = placa;
        this.precioAlquiler = precioAlquiler;
        this.litrosInicial = litrosInicial;
    }

    public int getReservaId() { return reservaId; }
    public void setReservaId(int reservaId) { this.reservaId = reservaId; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public double getPrecioAlquiler() { return precioAlquiler; }
    public void setPrecioAlquiler(double precioAlquiler) { this.precioAlquiler = precioAlquiler; }

    public double getLitrosInicial() { return litrosInicial; }
    public void setLitrosInicial(double litrosInicial) { this.litrosInicial = litrosInicial; }

    public double getLitrosFinal() { return litrosFinal; }
    public void setLitroFinal (double litrosFinal) { this.litrosFinal = litrosFinal; }
}
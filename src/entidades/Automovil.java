/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author rebaz
 */

public class Automovil {
    private String placa;
    private String modelo;
    private String color;
    private String marca;
    private int garajeId;
    private String estado; // "Disponible", "Reservado", "En mantenimiento"

    public Automovil() {
        this("ND", "ND", "ND", "ND", 0, "ND");
    }

    public Automovil(String placa, String modelo, String color, String marca, int garajeId) {
        this.placa = placa;
        this.modelo = modelo;
        this.color = color;
        this.marca = marca;
        this.garajeId = garajeId;
    }

    public Automovil(String placa, String modelo, String color, String marca, int garajeId, String estado) {
        this.placa = placa;
        this.modelo = modelo;
        this.color = color;
        this.marca = marca;
        this.garajeId = garajeId;
        this.estado = estado;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getGarajeId() {
        return garajeId;
    }

    public void setGarajeId(int garajeId) {
        this.garajeId = garajeId;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author rebaz
 */

public class Garaje {
    private int garajeId;
    private String nombre;
    private String ubicacion;

    public Garaje() {
        this(0, "ND", "ND");
    }

    public Garaje(int garajeId, String nombre, String ubicacion) {
        this.garajeId = garajeId;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public int getGarajeId() {
        return garajeId;
    }

    public void setGarajeId(int garajeId) {
        this.garajeId = garajeId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
}

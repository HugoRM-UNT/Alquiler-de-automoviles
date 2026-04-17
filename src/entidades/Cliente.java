/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author rebaz
 */
public class Cliente {
    
    private int clienteId;
    private String dni;
    private String nombre;
    private String direccion;
    private String telefono;
    private Integer sponsorId; // Puede ser null
    private String sponsorNombre; // También puede ser null

    public Cliente() {
        this(0, "ND", "ND", "ND", "ND", null, "ND");
    }
    
    //Sin sponsor
    public Cliente(int clienteId, String dni, String nombre, String direccion, String telefono, Integer sponsorId) {
        this.clienteId = clienteId;
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.sponsorId = sponsorId;
    }
    
    //Con sponsor
    public Cliente(int clienteId, String dni, String nombre, String direccion, String telefono, Integer sponsorId, String sponsorNombre) {
        this.clienteId = clienteId;
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.sponsorId = sponsorId;
        this.sponsorNombre = sponsorNombre;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Integer getSponsorId() {
        return sponsorId;
    }

    public void setSponsorId(Integer sponsorId) {
        this.sponsorId = sponsorId;
    }

    public String getSponsorNombre() {
        return sponsorNombre;
    }

    public void setSponsorNombre(String sponsorNombre) {
        this.sponsorNombre = sponsorNombre;
    }
}

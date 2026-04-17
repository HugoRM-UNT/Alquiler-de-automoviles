/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author rebaz
 */

public class Usuario {
    private int usuarioId;
    private String username;
    private String password;
    private int tipoUsuario; // 1=Admin, 2=Empleado
    private Integer agenciaId; // Puede ser null para admin

    public Usuario(int usuarioId, String username, String password, int tipoUsuario, Integer agenciaId) {
        this.usuarioId = usuarioId;
        this.username = username;
        this.password = password;
        this.tipoUsuario = tipoUsuario;
        this.agenciaId = agenciaId;
    }

    // Getters y setters
    public int getUsuarioId() { return usuarioId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getTipoUsuario() { return tipoUsuario; }
    public Integer getAgenciaId() { return agenciaId; }

    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setTipoUsuario(int tipoUsuario) { this.tipoUsuario = tipoUsuario; }
    public void setAgenciaId(Integer agenciaId) { this.agenciaId = agenciaId; }
}
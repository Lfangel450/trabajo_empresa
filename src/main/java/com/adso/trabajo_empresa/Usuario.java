package com.adso.trabajo_empresa;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad Usuario: Mapea la tabla 'usuarios' en la base de datos.
 * Componente formativo: Construcción de API.
 */
@Entity
@Table(name = "usuarios") // Define el nombre explícito de la tabla
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String usuario;
    private String contrasena;

    // Constructor vacío requerido por JPA
    public Usuario() {}

    // Getters y Setters para encapsulamiento
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}

package com.adso.trabajo_empresa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio Usuario: Gestiona las operaciones CRUD contra la base de datos.
 */
@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    
    // Método personalizado (Query Method):
    // Spring Boot implementará automáticamente la consulta SQL por debajo:
    // SELECT * FROM usuarios WHERE usuario = ? AND contrasena = ?
    Usuario findByUsuarioAndContrasena(String usuario, String contrasena);
}
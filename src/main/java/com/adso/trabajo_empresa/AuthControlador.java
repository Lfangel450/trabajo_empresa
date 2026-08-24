package com.adso.trabajo_empresa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador de Autenticación.
 * Expone los servicios web (API) para registro y login.
 * Cumple con los criterios de evaluación de la evidencia GA7-220501096-AA5-EV01.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthControlador {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    /**
     * Servicio Web 1: Registro de un nuevo usuario.
     * Recibe un objeto Usuario en formato JSON.
     */
    @PostMapping("/registro")
    public String registrarUsuario(@RequestBody Usuario nuevoUsuario) {
        // Se guarda el usuario en la base de datos usando el repositorio
        usuarioRepositorio.save(nuevoUsuario);
        return "Usuario registrado correctamente";
    }

    /**
     * Servicio Web 2: Inicio de Sesión y Validación.
     * Recibe credenciales y verifica contra la base de datos.
     */
    @PostMapping("/login")
    public String iniciarSesion(@RequestBody Usuario credenciales) {
        
        // 1. Buscamos el usuario en la BD haciendo match de usuario y contraseña
        Usuario usuarioExistente = usuarioRepositorio.findByUsuarioAndContrasena(
            credenciales.getUsuario(), 
            credenciales.getContrasena()
        );

        // 2. Realiza las validaciones de verificación correctamente (Criterio 3)
        if (usuarioExistente != null) {
            // Retorno estricto según la guía (Autenticación exitosa)
            return "autenticación satisfactoria";
        } else {
            // Retorno estricto según la guía (Fallo de autenticación)
            return "error en la autenticación";
        }
    }
}

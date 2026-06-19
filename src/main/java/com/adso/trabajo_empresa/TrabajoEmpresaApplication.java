/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.adso.trabajo_empresa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Properties;

@SpringBootApplication
public class TrabajoEmpresaApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(TrabajoEmpresaApplication.class);

        // Especificar el atributo 'url' y credenciales directamente aquí
        Properties properties = new Properties();
        properties.setProperty("spring.datasource.url", "jdbc:mysql://localhost:3306/proyecto_cafe?useSSL=false&serverTimezone=UTC");
        properties.setProperty("spring.datasource.username", "root");
        properties.setProperty("spring.datasource.password", "Placa63389."); // Si tienes contraseña en Heidi, ponla aquí dentro de las comillas
        
        // Configuración para que Hibernate maneje la tabla automáticamente
        properties.setProperty("spring.jpa.hibernate.ddl-auto", "update");
        properties.setProperty("spring.jpa.properties.hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        properties.setProperty("spring.jpa.show-sql", "true");
        
        application.setDefaultProperties(properties);
        application.run(args);
    }
}

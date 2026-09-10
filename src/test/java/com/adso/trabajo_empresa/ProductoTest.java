package com.adso.trabajo_empresa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    public void testCrearProducto() {
        // 1. Preparamos los datos (Simulamos lo que haría el usuario)
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombre("Café Especial");
        nuevoProducto.setPrecio(15000.0);

        // 2. Ejecutamos la validación (Prueba unitaria)
        assertNotNull(nuevoProducto.getNombre(), "El nombre del producto no debería ser nulo");
        assertEquals("Café Especial", nuevoProducto.getNombre(), "El nombre no coincide");
        assertEquals(15000.0, nuevoProducto.getPrecio(), "El precio no coincide");
        
        System.out.println("¡Prueba Unitaria Exitosa: El módulo de Producto funciona correctamente!");
    }
}
package com.miempresa.entidad;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ProductoTest {

    @Test
    void testGetNombre() {
        Producto producto = new Producto("Portatil", 1000);
        assertEquals("Portatil", producto.getNombre());
    }

    @Test
    void testGetPrecio() {
        Producto producto = new Producto("Portatil", 1000);
        assertEquals(1000, producto.getPrecio());
    }

    @Test
    void testSetNombre() {
        Producto producto = new Producto("Portatil", 1000);
        producto.setNombre("Tablet");
        assertEquals("Tablet", producto.getNombre());
    }

    @Test
    void testSetPrecio() {
        Producto producto = new Producto("Portatil", 1000);
        producto.setPrecio(1200);
        assertEquals(1200, producto.getPrecio());
    }

    @Test
    void testSetPrecioNegativo() {
        Producto producto = new Producto("Portatil", 1000);

        assertThrows(IllegalArgumentException.class, () -> {
            producto.setPrecio(-10);
        });
    }
}
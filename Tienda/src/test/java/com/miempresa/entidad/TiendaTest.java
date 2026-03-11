package com.miempresa.entidad;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


	
	import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;

	import static org.junit.jupiter.api.Assertions.*;

	class TiendaTest {

	    private Tienda tienda;

	    @Test
	    void testAgregarProducto() {
	        Producto producto = new Producto("Portatil", 1000);

	        tienda.agregarProducto(producto);

	        assertEquals(1, tienda.obtenerProductos().size());
	        assertEquals("Portatil", tienda.obtenerProductos().get(0).getNombre());
	    }

	    @Test
	    void testObtenerProductos() {
	        tienda.agregarProducto(new Producto("Mouse", 20));
	        tienda.agregarProducto(new Producto("Teclado", 50));

	        assertEquals(2, tienda.obtenerProductos().size());
	    }

	    @Test
	    void testCalcularPrecioTotal() {
	        tienda.agregarProducto(new Producto("Monitor", 200));
	        tienda.agregarProducto(new Producto("Teclado", 50));

	        double total = tienda.calcularPrecioTotal();

	        assertEquals(250, total);
	    }

	@BeforeEach
	void setUp() throws Exception {
	}

	@Test
	void test() {
		fail("Not yet implemented");
	}

}

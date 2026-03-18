package com.endes.entidad;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ComercialTest {
	
	@Test
	void testGetVentas() {
		Comercial comercial = new Comercial("12345678A", "Juan", "Pérez", 1500.0, 5000.0);
		
		assertEquals(5000.0, comercial.getVentas());
	}
		
	@Test
	void testSetVentas(double ventas) {
		Comercial comercial = new Comercial("12345678A", "Juan", "Pérez", 1500.0, 5000.0);
		
		comercial.setVentas(6000.0);
		
		assertEquals(6000.0, comercial.getVentas());
	}
	
	@Test
	void testCalcularExtra() {
		Comercial comercial = new Comercial("12345678A", "Juan", "Pérez", 1500.0, 5000.0);
		
		double sueldoEsperado = 1500.0 + (5000.0 * 0.10);
		
		assertEquals(sueldoEsperado, comercial.getSueldo());
	}
	
	@Test
	void testGetSueldo() {
		Comercial comercial = new Comercial("12345678A", "Juan", "Pérez", 1500.0, 5000.0);
		
		double sueldoEsperado = 1500.0 + (5000.0 * 0.10);
		
		assertEquals(sueldoEsperado, comercial.getSueldo());
	}
	
}

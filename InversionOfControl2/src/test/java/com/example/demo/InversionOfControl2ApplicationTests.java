package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/* El proyecto no tiene una clase @SpringBootApplication, asi que se prueban las clases directamente */
class InversionOfControl2ApplicationTests {

	@Test
	void cadaEmpleadoDescribeSusTareas() {
		assertEquals("Gestiono las cuenstiones relativas a mis empleados de la empresa", new JefeEmpleado().getTareas());
		assertEquals("Gestionar la PLantilla de la empresa", new DirectorEmpleado().getTareas());
		assertEquals("Gestionar la Agenda de lo jefes", new SecretarioEmpleado().getTareas());
	}

}

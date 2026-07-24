package spotify.tests.gestores;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.cliente.logincliente.GestorClientes;
import spotify.modelo.pojos.Cliente;

/**
 * Esta clase prueba los metodos de GestorClientes.
 */
public class TestGestorClientes {

	private GestorClientes gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorClientes();
	}

	/**
	 * Comprobamos que el gestor se crea correctamente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void gestorClientesNoEsNull() {
		assertNotNull(gestor);
	}

	/**
	 * Comprobamos que el login correcto devuelve un cliente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void loginClienteCorrecto() {
		Cliente c = gestor.loginCliente("laurapremium", "1234");

		assertNotNull(c);
		assertEquals("laurapremium", c.getUsuario());
	}

	/**
	 * Comprobamos que si el usuario esta vacio devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginUsuarioVacioDevuelveNull() {
		Cliente c = gestor.loginCliente("", "1234");

		assertNull(c);
	}

	/**
	 * Comprobamos que si la contrasena esta vacia devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginContrasenaVaciaDevuelveNull() {
		Cliente c = gestor.loginCliente("juanfree", "");

		assertNull(c);
	}

	/**
	 * Comprobamos que se registra un cliente usando el gestor.
	 *
	 * Caso: Normal
	 */
	@Test
	public void registrarClienteCorrectamente() {
		String usuario = "gestor" + System.currentTimeMillis();

		Cliente c = new Cliente();
		c.setNombre("Cliente");
		c.setApellido("Gestor");
		c.setUsuario(usuario);
		c.setContrasena("1234");
		c.setFechaNacimiento(LocalDate.of(2001, 5, 10));
		c.setFechaRegistro(LocalDate.now());
		c.setEsPremium(false);
		c.setIdioma("ES");

		gestor.registrarCliente(c);

		Cliente login = gestor.loginCliente(usuario, "1234");

		assertNotNull(login);
		assertEquals(usuario, login.getUsuario());
	}
}

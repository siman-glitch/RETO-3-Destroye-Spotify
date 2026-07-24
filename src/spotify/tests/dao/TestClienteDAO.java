package spotify.tests.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import java.time.LocalDate;

import org.junit.Test;

import spotify.modelo.dao.cliente.login.ClienteDAO;
import spotify.modelo.pojos.Cliente;

/**
 * Esta clase prueba los metodos de ClienteDAO.
 */
public class TestClienteDAO {

	private static ClienteDAO clientedao;

	/**
	 * Comprobamos que el login funciona correctamente cuando el cliente existe en la BD.
	 *
	 * Caso: Normal
	 */
	@Test
	public void loginClienteCorrecto() {
		clientedao = new ClienteDAO();

		Cliente c = clientedao.logincliente("juanfree", "1234");

		assertNotNull(c);
		assertEquals("juanfree", c.getUsuario());
		assertEquals("Juan", c.getNombre());
	}

	/**
	 * Comprobamos que el login devuelve null cuando la contrasena es incorrecta.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginClienteIncorrecto() {
		clientedao = new ClienteDAO();

		Cliente c = clientedao.logincliente("juanfree", "0000");

		assertNull(c);
	}

	/**
	 * Comprobamos que el login devuelve null si el usuario no existe.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginClienteNoExiste() {
		clientedao = new ClienteDAO();

		Cliente c = clientedao.logincliente("usuario_inventado", "1234");

		assertNull(c);
	}

	/**
	 * Comprobamos que se genera una excepcion NullPointerException cuando el DAO es null.
	 *
	 * Caso: Excepcion
	 */
	@Test(expected = NullPointerException.class)
	public void loginConDAONull() {
		ClienteDAO dao = null;

		dao.logincliente("juanfree", "1234");
	}

	/**
	 * Comprobamos que se puede insertar un cliente y despues hacer login con el.
	 *
	 * Caso: Normal
	 */
	@Test
	public void insertarClienteCorrectamente() {
		clientedao = new ClienteDAO();

		String usuario = "testjunit" + System.currentTimeMillis();

		Cliente c = new Cliente();
		c.setNombre("Test");
		c.setApellido("JUnit");
		c.setUsuario(usuario);
		c.setContrasena("1234");
		c.setFechaNacimiento(LocalDate.of(2000, 1, 1));
		c.setFechaRegistro(LocalDate.now());
		c.setEsPremium(false);
		c.setIdioma("ES");

		clientedao.insertCliente(c);

		Cliente login = clientedao.logincliente(usuario, "1234");

		assertNotNull(login);
		assertEquals(usuario, login.getUsuario());
	}
}

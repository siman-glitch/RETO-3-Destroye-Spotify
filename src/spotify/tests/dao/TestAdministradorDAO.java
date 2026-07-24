package spotify.tests.dao;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import spotify.modelo.dao.admin.login.AdministradorDAO;

/**
 * Esta clase prueba los metodos de AdministradorDAO.
 */
public class TestAdministradorDAO {

	/**
	 * Comprobamos que el administrador puede iniciar sesion con datos correctos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void loginAdminCorrecto() {
		AdministradorDAO dao = new AdministradorDAO();

		boolean correcto = dao.loginAdmin("admin", "1234");

		assertTrue(correcto);
	}

	/**
	 * Comprobamos que el administrador no puede iniciar sesion con una contrasena falsa.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginAdminIncorrecto() {
		AdministradorDAO dao = new AdministradorDAO();

		boolean correcto = dao.loginAdmin("admin", "0000");

		assertFalse(correcto);
	}

	/**
	 * Comprobamos que se genera NullPointerException cuando el DAO es null.
	 *
	 * Caso: Excepcion
	 */
	@Test(expected = NullPointerException.class)
	public void loginAdminConDAONull() {
		AdministradorDAO dao = null;

		dao.loginAdmin("admin", "1234");
	}
}

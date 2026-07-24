package spotify.tests.gestores;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.admin.login.GestorAdmin;

/**
 * Esta clase prueba los metodos de GestorAdmin.
 */
public class TestGestorAdmin {

	private GestorAdmin gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorAdmin();
	}

	/**
	 * Comprobamos que el gestor no es null.
	 *
	 * Caso: Normal
	 */
	@Test
	public void gestorAdminNoEsNull() {
		assertNotNull(gestor);
	}

	/**
	 * Comprobamos que el login correcto devuelve true.
	 *
	 * Caso: Normal
	 */
	@Test
	public void loginAdminCorrecto() {
		boolean correcto = gestor.loginAdmin("admin", "1234");

		assertTrue(correcto);
	}

	/**
	 * Comprobamos que el login incorrecto devuelve false.
	 *
	 * Caso: Error
	 */
	@Test
	public void loginAdminIncorrecto() {
		boolean correcto = gestor.loginAdmin("admin", "mal");

		assertFalse(correcto);
	}
}

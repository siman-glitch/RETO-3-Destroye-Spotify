package spotify.tests.Exceptions;

import org.junit.Test;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.modelo.dao.cliente.login.ClienteDAO;
import spotify.modelo.dao.cliente.playlist.PlaylistDAO;

/**
 * Esta clase prueba casos de excepcion sencillos del proyecto.
 */
public class TestNullExceptions {

	/**
	 * Comprobamos que se lanza NullPointerException si ClienteDAO es null.
	 *
	 * Caso: Excepcion
	 */
	@Test(expected = NullPointerException.class)
	public void clienteDAONull() {
		ClienteDAO dao = null;

		dao.logincliente("juanfree", "1234");
	}

	/**
	 * Comprobamos que se lanza NullPointerException si PlaylistDAO es null.
	 *
	 * Caso: Excepcion
	 */
	@Test(expected = NullPointerException.class)
	public void playlistDAONull() {
		PlaylistDAO dao = null;

		dao.getPlaylistsPorCliente(1);
	}

	/**
	 * Comprobamos que se lanza NullPointerException si GestorPlaylist es null.
	 *
	 * Caso: Excepcion
	 */
	@Test(expected = NullPointerException.class)
	public void gestorPlaylistNull() {
		GestorPlaylist gestor = null;

		gestor.getMisPlaylist(1);
	}
}

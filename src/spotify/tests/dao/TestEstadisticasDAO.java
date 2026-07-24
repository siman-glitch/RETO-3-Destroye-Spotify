package spotify.tests.dao;

import static org.junit.Assert.assertNotNull;

import java.util.ArrayList;

import org.junit.Test;

import spotify.modelo.dao.Estadisticas.EstadisticasDAO;

/**
 * Esta clase prueba los metodos de EstadisticasDAO.
 */
public class TestEstadisticasDAO {

	/**
	 * Comprobamos que la vista de canciones favoritas devuelve una lista.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesFavoritasNoEsNull() {
		EstadisticasDAO dao = new EstadisticasDAO();

		ArrayList<String> datos = dao.getCancionesFavoritas();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que la vista de podcasts favoritos devuelve una lista.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastsFavoritosNoEsNull() {
		EstadisticasDAO dao = new EstadisticasDAO();

		ArrayList<String> datos = dao.getPodcastsFavoritos();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que la vista de audios mas escuchados devuelve una lista.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getAudiosMasEscuchadosNoEsNull() {
		EstadisticasDAO dao = new EstadisticasDAO();

		ArrayList<String> datos = dao.getAudiosMasEscuchados();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que la vista de playlists favoritas devuelve una lista.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPlaylistsFavoritasNoEsNull() {
		EstadisticasDAO dao = new EstadisticasDAO();

		ArrayList<String> datos = dao.getPlaylistsFavoritas();

		assertNotNull(datos);
	}
}

package spotify.tests.gestores;

import static org.junit.Assert.assertNotNull;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.Estadisticas.GestorEstadisticas;

/**
 * Esta clase prueba los metodos de GestorEstadisticas.
 */
public class TestGestorEstadisticas {

	private GestorEstadisticas gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorEstadisticas();
	}

	/**
	 * Comprobamos que se cargan canciones favoritas.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesFavoritasNoEsNull() {
		ArrayList<String> datos = gestor.getCancionesFavoritas();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que se cargan podcasts favoritos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastsFavoritosNoEsNull() {
		ArrayList<String> datos = gestor.getPodcastsFavoritos();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que se cargan audios mas escuchados.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getAudiosMasEscuchadosNoEsNull() {
		ArrayList<String> datos = gestor.getAudiosMasEscuchados();

		assertNotNull(datos);
	}

	/**
	 * Comprobamos que se cargan playlists favoritas.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPlaylistsFavoritasNoEsNull() {
		ArrayList<String> datos = gestor.getPlaylistsFavoritas();

		assertNotNull(datos);
	}
}

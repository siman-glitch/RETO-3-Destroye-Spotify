package spotify.tests.gestores;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.cliente.podcast.GestorPodcast;
import spotify.modelo.pojos.Podcast;
import spotify.modelo.pojos.Podcaster;

/**
 * Esta clase prueba los metodos de GestorPodcast.
 */
public class TestGestorPodcast {

	private GestorPodcast gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorPodcast();
	}

	/**
	 * Comprobamos que se cargan podcasters.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastersCorrecto() {
		ArrayList<Podcaster> podcasters = gestor.getPodcasters();

		assertNotNull(podcasters);
		assertTrue(podcasters.size() > 0);
	}

	/**
	 * Comprobamos que se cargan podcasts de un podcaster.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastsCorrecto() {
		ArrayList<Podcast> podcasts = gestor.getPodcastsByPodcaster("A0003");

		assertNotNull(podcasts);
		assertTrue(podcasts.size() > 0);
	}

	/**
	 * Comprobamos que si el podcaster no tiene podcasts devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void getPodcastsPodcasterNoExisteDevuelveNull() {
		ArrayList<Podcast> podcasts = gestor.getPodcastsByPodcaster("A9999");

		assertNull(podcasts);
	}
}

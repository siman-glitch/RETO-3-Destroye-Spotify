package spotify.tests.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Test;

import spotify.modelo.dao.cliente.podcast.PodcastDAO;
import spotify.modelo.dao.cliente.podcast.PodcasterDAO;
import spotify.modelo.pojos.Podcast;
import spotify.modelo.pojos.Podcaster;

/**
 * Esta clase prueba los metodos DAO relacionados con podcast.
 */
public class TestPodcastDAO {

	/**
	 * Comprobamos que se cargan podcasters desde la BD.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastersCorrecto() {
		PodcasterDAO dao = new PodcasterDAO();

		ArrayList<Podcaster> podcasters = dao.getPodcasters();

		assertNotNull(podcasters);
		assertTrue(podcasters.size() > 0);
	}

	/**
	 * Comprobamos que se cargan podcasts de un podcaster existente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPodcastsPorPodcasterCorrecto() {
		PodcastDAO dao = new PodcastDAO();

		ArrayList<Podcast> podcasts = dao.getPodcastsByPodcaster("A0003");

		assertNotNull(podcasts);
		assertTrue(podcasts.size() > 0);
	}

	/**
	 * Comprobamos que si el podcaster no existe devuelve lista vacia.
	 *
	 * Caso: Error
	 */
	@Test
	public void getPodcastsPodcasterNoExiste() {
		PodcastDAO dao = new PodcastDAO();

		ArrayList<Podcast> podcasts = dao.getPodcastsByPodcaster("A9999");

		assertNotNull(podcasts);
		assertEquals(0, podcasts.size());
	}
}

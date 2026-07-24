package spotify.tests.gestores;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Test;

import spotify.modelo.dao.cliente.musica.AlbumDAO;
import spotify.modelo.dao.cliente.musica.ArtistaDAO;
import spotify.modelo.dao.cliente.musica.CancionDAO;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Musico;

/**
 * Esta clase prueba los metodos DAO relacionados con musica.
 */
public class TestMusicaDAO {

	/**
	 * Comprobamos que se cargan los musicos desde la BD.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getMusicosDevuelveDatos() {
		ArtistaDAO dao = new ArtistaDAO();

		ArrayList<Musico> musicos = dao.getMusicos();

		assertNotNull(musicos);
		assertTrue(musicos.size() > 0);
	}

	/**
	 * Comprobamos que se cargan los albumes de un musico existente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getAlbumesPorMusicoCorrecto() {
		AlbumDAO dao = new AlbumDAO();

		ArrayList<Album> albumes = dao.getAlbumesPorMusico("A0001");

		assertNotNull(albumes);
		assertTrue(albumes.size() > 0);
		assertEquals("Scorpion", albumes.get(0).getTitulo());
	}

	/**
	 * Comprobamos que si el musico no existe devuelve una lista vacia.
	 *
	 * Caso: Error
	 */
	@Test
	public void getAlbumesMusicoNoExiste() {
		AlbumDAO dao = new AlbumDAO();

		ArrayList<Album> albumes = dao.getAlbumesPorMusico("A9999");

		assertNotNull(albumes);
		assertEquals(0, albumes.size());
	}

	/**
	 * Comprobamos que cuenta las canciones de un album existente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void contarCancionesAlbumCorrecto() {
		AlbumDAO dao = new AlbumDAO();

		int total = dao.contarCanciones("AL001");

		assertEquals(3, total);
	}

	/**
	 * Comprobamos que un album inexistente tiene 0 canciones.
	 *
	 * Caso: Error
	 */
	@Test
	public void contarCancionesAlbumNoExiste() {
		AlbumDAO dao = new AlbumDAO();

		int total = dao.contarCanciones("AL999");

		assertEquals(0, total);
	}

	/**
	 * Comprobamos que se cargan las canciones de un album.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesAlbumCorrecto() {
		CancionDAO dao = new CancionDAO();

		ArrayList<Cancion> canciones = dao.getCanciones("AL001");

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
		assertEquals("Gods Plan", canciones.get(0).getTitulo());
	}
}

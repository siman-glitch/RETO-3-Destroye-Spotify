package spotify.tests.gestores;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.cliente.musica.GestorMusica;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Musico;

/**
 * Esta clase prueba los metodos de GestorMusica.
 */
public class TestGestorMusica {

	private GestorMusica gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorMusica();
	}

	/**
	 * Comprobamos que se cargan musicos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getMusicosCorrecto() {
		ArrayList<Musico> musicos = gestor.getMusicos();

		assertNotNull(musicos);
		assertTrue(musicos.size() > 0);
	}

	/**
	 * Comprobamos que se cargan albumes de un musico.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getAlbumesCorrecto() {
		ArrayList<Album> albumes = gestor.getAlbumes("A0001");

		assertNotNull(albumes);
		assertTrue(albumes.size() > 0);
	}

	/**
	 * Comprobamos que si el musico no existe el gestor devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void getAlbumesMusicoNoExisteDevuelveNull() {
		ArrayList<Album> albumes = gestor.getAlbumes("A9999");

		assertNull(albumes);
	}

	/**
	 * Comprobamos que el gestor cuenta canciones correctamente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void contarCancionesCorrecto() {
		int total = gestor.contarCanciones("AL001");

		assertEquals(3, total);
	}

	/**
	 * Comprobamos que se cargan canciones de un album.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesCorrecto() {
		ArrayList<Cancion> canciones = gestor.getCanciones("AL001");

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
	}
}

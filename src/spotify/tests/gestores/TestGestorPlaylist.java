package spotify.tests.gestores;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Playlist;

/**
 * Esta clase prueba los metodos de GestorPlaylist.
 */
public class TestGestorPlaylist {

	private GestorPlaylist gestor;

	/**
	 * Inicializamos el gestor antes de cada test.
	 */
	@Before
	public void prepararGestor() {
		gestor = new GestorPlaylist();
	}

	/**
	 * Comprobamos que el gestor no es null.
	 *
	 * Caso: Normal
	 */
	@Test
	public void gestorPlaylistNoEsNull() {
		assertNotNull(gestor);
	}

	/**
	 * Comprobamos que se cargan las playlists del cliente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getMisPlaylistCorrecto() {
		ArrayList<Playlist> playlists = gestor.getMisPlaylist(1);

		assertNotNull(playlists);
		assertTrue(playlists.size() > 0);
	}

	/**
	 * Comprobamos que se puede obtener una playlist por titulo.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPlaylistPorTituloCorrecto() {
		Playlist playlist = gestor.getPlaylistPorTitulo(1, "Mi Rap");

		assertNotNull(playlist);
		assertEquals("Mi Rap", playlist.getTitulo());
	}

	/**
	 * Comprobamos que si el titulo no existe devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void getPlaylistPorTituloNoExiste() {
		Playlist playlist = gestor.getPlaylistPorTitulo(1, "No existe");

		assertNull(playlist);
	}

	/**
	 * Comprobamos que se cargan canciones de una playlist.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesDePlaylistCorrecto() {
		ArrayList<String> canciones = gestor.getCancionesDePlaylist(1);

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
	}

	/**
	 * Comprobamos que se cargan canciones como objetos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesObjetosDePlaylistCorrecto() {
		ArrayList<Cancion> canciones = gestor.getCancionesObjetosDePlaylist(1);

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
	}

	/**
	 * Comprobamos que se obtiene el id de un audio por el nombre.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getIdAudioPorNombreCorrecto() {
		String idAudio = gestor.getIdAudioPorNombre("Gods Plan");

		assertEquals("AU001", idAudio);
	}

	/**
	 * Comprobamos que se crea una playlist premium y se devuelve el objeto.
	 *
	 * Caso: Normal
	 */
	@Test
	public void crearPlaylistPremiumCorrecto() {
		Playlist playlist = gestor.crearPlaylistYDevolver(2, "PREMIUM", "JUnit Premium " + System.currentTimeMillis());

		assertNotNull(playlist);
		assertTrue(playlist.getIdPlaylist() > 0);
	}

	/**
	 * Comprobamos que borrar una playlist inexistente devuelve false.
	 *
	 * Caso: Error
	 */
	@Test
	public void borrarPlaylistNoExiste() {
		boolean borrado = gestor.borrarPlaylistPorTitulo(1, "No existe");

		assertFalse(borrado);
	}

	/**
	 * Comprobamos que se puede insertar una playlist y devolver su id.
	 *
	 * Caso: Normal
	 */
	@Test
	public void insertarPlaylistYDevolverIdCorrecto() {
		Playlist playlist = new Playlist();
		playlist.setTitulo("JUnit Gestor " + System.currentTimeMillis());
		playlist.setFechaCreacion(LocalDate.now());
		playlist.setIdCleinte(1);

		int id = gestor.insertarPlaylistYDevolverId(playlist);

		assertTrue(id > 0);
	}
}

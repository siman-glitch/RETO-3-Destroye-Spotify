package spotify.tests.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Test;

import spotify.modelo.dao.cliente.playlist.PlaylistDAO;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Playlist;

/**
 * Esta clase prueba los metodos de PlaylistDAO.
 */
public class TestPlaylistDAO {

	/**
	 * Comprobamos que se cargan las playlists de un cliente existente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPlaylistsPorClienteCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		ArrayList<Playlist> playlists = dao.getPlaylistsPorCliente(1);

		assertNotNull(playlists);
		assertTrue(playlists.size() > 0);
	}

	/**
	 * Comprobamos que un cliente inexistente devuelve lista vacia.
	 *
	 * Caso: Error
	 */
	@Test
	public void getPlaylistsClienteNoExiste() {
		PlaylistDAO dao = new PlaylistDAO();

		ArrayList<Playlist> playlists = dao.getPlaylistsPorCliente(9999);

		assertNotNull(playlists);
		assertEquals(0, playlists.size());
	}

	/**
	 * Comprobamos que se obtiene una playlist por titulo.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getPlaylistPorTituloCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		Playlist playlist = dao.getPlaylistPorTitulo(1, "Mi Rap");

		assertNotNull(playlist);
		assertEquals("Mi Rap", playlist.getTitulo());
	}

	/**
	 * Comprobamos que una playlist que no existe devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void getPlaylistPorTituloNoExiste() {
		PlaylistDAO dao = new PlaylistDAO();

		Playlist playlist = dao.getPlaylistPorTitulo(1, "No existe");

		assertNull(playlist);
	}

	/**
	 * Comprobamos que se cargan los nombres de canciones de una playlist.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesDePlaylistCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		ArrayList<String> canciones = dao.getCancionesDePlaylist(1);

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
	}

	/**
	 * Comprobamos que se cargan canciones como objetos de una playlist.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getCancionesObjetosDePlaylistCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		ArrayList<Cancion> canciones = dao.getCancionesObjetosDePlaylist(1);

		assertNotNull(canciones);
		assertTrue(canciones.size() > 0);
	}

	/**
	 * Comprobamos que se puede buscar un audio por nombre.
	 *
	 * Caso: Normal
	 */
	@Test
	public void getIdAudioPorNombreCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		String idAudio = dao.getIdAudioPorNombre("Gods Plan");

		assertEquals("AU001", idAudio);
	}

	/**
	 * Comprobamos que si el audio no existe devuelve null.
	 *
	 * Caso: Error
	 */
	@Test
	public void getIdAudioPorNombreNoExiste() {
		PlaylistDAO dao = new PlaylistDAO();

		String idAudio = dao.getIdAudioPorNombre("Cancion inventada");

		assertNull(idAudio);
	}

	/**
	 * Comprobamos que se inserta una playlist y se devuelve su id.
	 *
	 * Caso: Normal
	 */
	@Test
	public void insertarPlaylistYDevolverIdCorrecto() {
		PlaylistDAO dao = new PlaylistDAO();

		Playlist playlist = new Playlist();
		playlist.setTitulo("JUnit " + System.currentTimeMillis());
		playlist.setFechaCreacion(LocalDate.now());
		playlist.setIdCleinte(1);

		int id = dao.insertarPlaylistYDevolverId(playlist);

		assertTrue(id > 0);
	}

	/**
	 * Comprobamos que borrar una playlist inexistente devuelve false.
	 *
	 * Caso: Error
	 */
	@Test
	public void borrarPlaylistInexistenteDevuelveFalse() {
		PlaylistDAO dao = new PlaylistDAO();

		boolean borrado = dao.deletePlaylistPorTitulo(1, "playlist no existe");

		assertFalse(borrado);
	}
}

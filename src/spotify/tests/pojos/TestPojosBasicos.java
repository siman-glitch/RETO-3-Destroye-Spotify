package spotify.tests.pojos;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.Test;

import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Artista;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Playlist;
import spotify.modelo.pojos.Podcast;

/**
 * Esta clase prueba los POJOS principales del proyecto.
 */
public class TestPojosBasicos {

	/**
	 * Comprobamos los getters y setters de Cliente.
	 *
	 * Caso: Normal
	 */
	@Test
	public void clienteGettersSetters() {
		Cliente c = new Cliente();
		c.setNombre("Juan");
		c.setApellido("Garcia");
		c.setUsuario("juanfree");
		c.setContrasena("1234");
		c.setIdioma("ES");
		c.setFechaNacimiento(LocalDate.of(2000, 5, 10));
		c.setFechaRegistro(LocalDate.now());
		c.setEsPremium(false);

		assertEquals("Juan", c.getNombre());
		assertEquals("Garcia", c.getApellido());
		assertEquals("juanfree", c.getUsuario());
		assertEquals("1234", c.getContrasena());
		assertEquals("ES", c.getIdioma());
		assertFalse(c.isEsPremium());
	}

	/**
	 * Comprobamos que la edad se calcula desde la fecha de nacimiento.
	 *
	 * Caso: Normal
	 */
	@Test
	public void clienteCalculaEdad() {
		Cliente c = new Cliente();
		c.setFechaNacimiento(LocalDate.now().minusYears(20));

		assertEquals(20, c.getEdad());
	}

	/**
	 * Comprobamos que Cancion guarda los datos principales.
	 *
	 * Caso: Normal
	 */
	@Test
	public void cancionGettersSetters() {
		Cancion c = new Cancion();
		c.setIdAudio("AU001");
		c.setTitulo("Gods Plan");
		c.setDuracion(3);
		c.setCancion("Multimedia/canciones/cancion1.wav");

		assertEquals("AU001", c.getIdAudio());
		assertEquals("Gods Plan", c.getTitulo());
		assertEquals(3, c.getDuracion());
		assertEquals("Multimedia/canciones/cancion1.wav", c.getCancion());
	}

	/**
	 * Comprobamos el estado de reproduccion de una cancion.
	 *
	 * Caso: Normal
	 */
	@Test
	public void cancionSonando() {
		Cancion c = new Cancion();

		assertTrue(c.sonando());

		c.setReproduciendo(true);

		assertFalse(c.sonando());
	}

	/**
	 * Comprobamos que Album guarda sus datos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void albumGettersSetters() {
		Album album = new Album();
		album.setIdAlbum("AL001");
		album.setTitulo("Scorpion");
		album.setGenero("Rap");
		album.setAnioPublicacion(2018);
		album.setImagen("imagen.jpg");
		album.setIdMusico("A0001");

		assertEquals("AL001", album.getIdAlbum());
		assertEquals("Scorpion", album.getTitulo());
		assertEquals("Rap", album.getGenero());
		assertEquals(2018, album.getAnioPublicacion());
		assertEquals("imagen.jpg", album.getImagen());
		assertEquals("A0001", album.getIdMusico());
	}

	/**
	 * Comprobamos que Playlist guarda sus datos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void playlistGettersSetters() {
		Playlist p = new Playlist();
		p.setIdPlaylist(1);
		p.setTitulo("Mi Rap");
		p.setFechaCreacion(LocalDate.now());
		p.setIdCleinte(1);

		assertEquals(1, p.getIdPlaylist());
		assertEquals("Mi Rap", p.getTitulo());
		assertEquals(1, p.getIdCleinte());
	}

	/**
	 * Comprobamos que Podcast guarda sus datos.
	 *
	 * Caso: Normal
	 */
	@Test
	public void podcastGettersSetters() {
		Podcast p = new Podcast();
		p.setIdAudio("AU010");
		p.setTitulo("Joe Rogan Podcast #1");
		p.setDuracion(60);
		p.setArchivo("archivo.wav");
		p.setColaboradores("2");
		p.setIdPodcaster("A0003");

		assertEquals("AU010", p.getIdAudio());
		assertEquals("Joe Rogan Podcast #1", p.getTitulo());
		assertEquals(60, p.getDuracion());
		assertEquals("archivo.wav", p.getArchivo());
		assertEquals("2", p.getColaboradores());
		assertEquals("A0003", p.getIdPodcaster());
	}

	/**
	 * Comprobamos que una cancion puede tener artistas invitados.
	 *
	 * Caso: Normal
	 */
	@Test
	public void cancionArtistasInvitados() {
		Cancion cancion = new Cancion();
		ArrayList<Artista> artistas = new ArrayList<Artista>();

		cancion.setArtistasInvitados(artistas);

		assertNotNull(cancion.getArtistasInvitados());
		assertEquals(0, cancion.getArtistasInvitados().size());
	}
}

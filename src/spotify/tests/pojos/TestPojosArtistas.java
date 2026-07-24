package spotify.tests.pojos;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Test;

import spotify.modelo.pojos.Musico;
import spotify.modelo.pojos.Podcaster;

/**
 * Esta clase prueba los POJOS de artistas y podcasters.
 */
public class TestPojosArtistas {

	/**
	 * Comprobamos los datos principales de Musico.
	 *
	 * Caso: Normal
	 */
	@Test
	public void musicoGettersSetters() {
		Musico m = new Musico();
		m.setIdArtista("A0001");
		m.setNombreArtista("Drake");
		m.setImagen("drake.jpg");
		m.setGenero("Rap");
		m.setDescripcion("Rapero canadiense");
		m.setFechaCreacion(LocalDate.of(2001, 1, 1));

		assertEquals("A0001", m.getIdArtista());
		assertEquals("Drake", m.getNombreArtista());
		assertEquals("drake.jpg", m.getImagen());
		assertEquals("Rap", m.getGenero());
		assertEquals("Rapero canadiense", m.getDescripcion());
	}

	/**
	 * Comprobamos los datos principales de Podcaster.
	 *
	 * Caso: Normal
	 */
	@Test
	public void podcasterGettersSetters() {
		Podcaster p = new Podcaster();
		p.setIdArtista("A0003");
		p.setNombreArtista("Joe Rogan");
		p.setImagen("podcast.jpg");
		p.setDescripcion("Podcaster famoso");

		assertEquals("A0003", p.getIdArtista());
		assertEquals("Joe Rogan", p.getNombreArtista());
		assertEquals("podcast.jpg", p.getImagen());
		assertEquals("Podcaster famoso", p.getDescripcion());
	}
}

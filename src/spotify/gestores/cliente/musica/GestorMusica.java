package spotify.gestores.cliente.musica;

import java.util.ArrayList;

import spotify.modelo.dao.cliente.musica.AlbumDAO;
import spotify.modelo.dao.cliente.musica.ArtistaDAO;
import spotify.modelo.dao.cliente.musica.CancionDAO;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Musico;

/**
 * Esta clase gestiona la musica del cliente.
 * Permite obtener musicos, albumes y canciones.
 */
public class GestorMusica {

	private ArtistaDAO artistaDao;
	private AlbumDAO albumDAO;
    private CancionDAO canciondao;

    /**
     * Metodo para obtener todos los musicos.
     * 
     * @return lista de musicos
     */
	public ArrayList<Musico> getMusicos() {

		// hna kansawbo object mn DAO
		artistaDao = new ArtistaDAO();

		// hna kan3yto l DAO bach tjib musicos mn BBDD
		ArrayList<Musico> musicos = artistaDao.getMusicos();

		// hna kancheckiw wash kaynin results
		if (musicos == null || musicos.isEmpty()) {

			return null;

		} else {

			// hna kanرجعو liste dyal musicos
			return musicos;
		}
	}

	/**
	 * Metodo para obtener los albumes de un musico.
	 * 
	 * @param idMusico id del musico
	 * @return lista de albumes
	 */
	public ArrayList<Album> getAlbumes(String idMusico) {

		// hna kansawbo object mn DAO
		albumDAO = new AlbumDAO();

		// hna kan3yto l DAO bach tjib albums dyal musico
		ArrayList<Album> albumes = albumDAO.getAlbumesPorMusico(idMusico);

		// hna kancheckiw wach kaynin albums
		if (albumes == null || albumes.isEmpty()) {

			System.out.println("album vacio");

			return null;

		} else {

			// hna kanرجعو liste dyal albums
			return albumes;
		}
	}
	
	/**
	 * Metodo para contar las canciones de un album.
	 * 
	 * @param idAlbum id del album
	 * @return numero total de canciones
	 */
	public int contarCanciones(String idAlbum) {

	    // créer DAO
	    albumDAO = new AlbumDAO();

	    // appeler méthode DAO
	    int total = albumDAO.contarCanciones(idAlbum);

	    // retourner total
	    return total;
	}
	
	
	/**
	 * Metodo para obtener las canciones de un album.
	 * 
	 * @param idAlbum id del album
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getCanciones(String idAlbum) {

		// hna kansawbo object mn DAO
		canciondao = new CancionDAO();

		// hna kan3yto l DAO bach tjib albums dyal musico
		ArrayList<Cancion> canciones = canciondao.getCanciones(idAlbum);

		// hna kancheckiw wach kaynin albums
		if (canciones == null || canciones.isEmpty()) {

			System.out.println("no hay canciones!");

			return null;

		} else {

			// hna kanرجعو liste dyal albums
			return canciones;
		}
	}
	


}
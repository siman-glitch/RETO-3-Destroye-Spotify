package spotify.gestores.admin.music;

import spotify.modelo.dao.admin.music.AdminAlbumDAO;
import spotify.modelo.pojos.Album;

/**
 * Esta clase gestiona los albumes del administrador.
 * Permite insertar, modificar y eliminar albumes.
 */
public class GestorAdminAlbum {

	private AdminAlbumDAO adminAlbumDAO;

	/**
	 * Constructor del gestor de albumes.
	 * Inicializa el DAO de albumes.
	 */
	public GestorAdminAlbum() {

		// hna kansaybo DAO dyal admin albumes
		adminAlbumDAO = new AdminAlbumDAO();
	}

	/**
	 * Metodo para insertar un album nuevo.
	 * 
	 * @param album album que se quiere insertar
	 */
	// hna kanzido album jdida
	public void insertarAlbum(Album album) {

		adminAlbumDAO.insertarAlbum(album);
	}

	/**
	 * Metodo para modificar un album.
	 * 
	 * @param album album que se quiere modificar
	 */
	// hna kanmodifiw album
	public void modificarAlbum(Album album) {

		adminAlbumDAO.modificarAlbum(album);
	}

	/**
	 * Metodo para eliminar un album.
	 * 
	 * @param idAlbum id del album que se quiere eliminar
	 */
	// hna kanmse7o album
	public void eliminarAlbum(String idAlbum) {

		adminAlbumDAO.eliminarAlbum(idAlbum);
	}
}
package spotify.gestores.admin.podcast;

import spotify.modelo.dao.admin.podcast.AdminPodcasterDAO;
import spotify.modelo.pojos.Podcaster;

/**
 * Esta clase gestiona los podcasters del administrador.
 * Permite insertar, modificar y eliminar podcasters.
 */
public class GestorAdminPodcaster {

	private AdminPodcasterDAO adminPodcasterDAO;

	/**
	 * Constructor del gestor de podcasters.
	 * Inicializa el DAO de podcasters.
	 */
	public GestorAdminPodcaster() {

		// hna kansaybo DAO dyal admin podcaster
		adminPodcasterDAO = new AdminPodcasterDAO();
	}

	/**
	 * Metodo para insertar un podcaster nuevo.
	 * 
	 * @param podcaster podcaster que se quiere insertar
	 */
	// hna kanzido podcaster jdida
	public void insertarPodcaster(Podcaster podcaster) {

		adminPodcasterDAO.insertarPodcaster(podcaster);
	}

	/**
	 * Metodo para modificar un podcaster.
	 * 
	 * @param podcaster podcaster que se quiere modificar
	 */
	// hna kanmodifiw podcaster
	public void modificarPodcaster(Podcaster podcaster) {

		adminPodcasterDAO.modificarPodcaster(podcaster);
	}

	/**
	 * Metodo para eliminar un podcaster.
	 * 
	 * @param idPodcaster id del podcaster que se quiere eliminar
	 */
	// hna kanmse7o podcaster
	public void eliminarPodcaster(String idPodcaster) {

		adminPodcasterDAO.eliminarPodcaster(idPodcaster);
	}
}
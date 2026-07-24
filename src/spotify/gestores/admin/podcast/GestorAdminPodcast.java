package spotify.gestores.admin.podcast;

import spotify.modelo.dao.admin.podcast.AdminPodcastDAO;
import spotify.modelo.pojos.Podcast;

/**
 * Esta clase gestiona los podcasts del administrador.
 * Permite insertar, modificar y eliminar podcasts.
 */
public class GestorAdminPodcast {

	private AdminPodcastDAO adminPodcastDAO;

	/**
	 * Constructor del gestor de podcasts.
	 * Inicializa el DAO de podcasts.
	 */
	public GestorAdminPodcast() {

		// hna kansaybo DAO dyal admin podcast
		adminPodcastDAO = new AdminPodcastDAO();
	}

	/**
	 * Metodo para insertar un podcast nuevo.
	 * 
	 * @param podcast podcast que se quiere insertar
	 */
	// hna kanzido podcast jdida
	public void insertarPodcast(Podcast podcast) {

		adminPodcastDAO.insertarPodcast(podcast);
	}

	/**
	 * Metodo para modificar un podcast.
	 * 
	 * @param podcast podcast que se quiere modificar
	 */
	// hna kanmodifiw podcast
	public void modificarPodcast(Podcast podcast) {

		adminPodcastDAO.modificarPodcast(podcast);
	}

	/**
	 * Metodo para eliminar un podcast.
	 * 
	 * @param idPodcast id del podcast que se quiere eliminar
	 */
	// hna kanmse7o podcast
	public void eliminarPodcast(String idPodcast) {

		adminPodcastDAO.eliminarPodcast(idPodcast);
	}
}
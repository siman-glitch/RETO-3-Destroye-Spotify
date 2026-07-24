package spotify.gestores.admin.music;

import spotify.modelo.dao.admin.music.AdminCancionDAO;
import spotify.modelo.pojos.Cancion;

/**
 * Esta clase gestiona las canciones del administrador.
 * Permite insertar, modificar y eliminar canciones.
 */
public class GestorAdminCancion {

	private AdminCancionDAO adminCancionDAO;

	/**
	 * Constructor del gestor de canciones.
	 * Inicializa el DAO de canciones.
	 */
	public GestorAdminCancion() {

		// hna kansaybo DAO dyal admin canciones
		adminCancionDAO = new AdminCancionDAO();
	}

	/**
	 * Metodo para insertar una cancion nueva.
	 * 
	 * @param cancion cancion que se quiere insertar
	 */
	// hna kanzido canción jdida
	public void insertarCancion(Cancion cancion) {

		adminCancionDAO.insertarCancion(cancion);
	}

	/**
	 * Metodo para modificar una cancion.
	 * 
	 * @param cancion cancion que se quiere modificar
	 */
	// hna kanmodifiw canción
	public void modificarCancion(Cancion cancion) {

		adminCancionDAO.modificarCancion(cancion);
	}

	/**
	 * Metodo para eliminar una cancion.
	 * 
	 * @param idCancion id de la cancion que se quiere eliminar
	 */
	// hna kanmse7o canción
	public void eliminarCancion(String idCancion) {

		adminCancionDAO.eliminarCancion(idCancion);
	}
}
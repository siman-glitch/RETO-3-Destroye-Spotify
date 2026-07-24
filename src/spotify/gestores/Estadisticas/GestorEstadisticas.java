package spotify.gestores.Estadisticas;

import java.util.ArrayList;

import spotify.modelo.dao.Estadisticas.EstadisticasDAO;

/**
 * Esta clase gestiona las estadisticas de Spotify.
 * Permite obtener canciones, podcasts y playlists favoritas.
 */
public class GestorEstadisticas {

	private EstadisticasDAO estadisticasDAO;

	/**
	 * Constructor del gestor de estadisticas.
	 * Inicializa el DAO de estadisticas.
	 */
	public GestorEstadisticas() {
		// hna kansaybo DAO dyal estadisticas
		estadisticasDAO = new EstadisticasDAO();
	}

	/**
	 * Metodo para obtener las canciones favoritas.
	 * 
	 * @return lista de canciones favoritas
	 */
	// hna kanjibo canciones favoritas
	public ArrayList<String> getCancionesFavoritas() {
		return estadisticasDAO.getCancionesFavoritas();
	}

	/**
	 * Metodo para obtener los podcasts favoritos.
	 * 
	 * @return lista de podcasts favoritos
	 */
	// hna kanjibo podcasts favoritos
	public ArrayList<String> getPodcastsFavoritos() {
		return estadisticasDAO.getPodcastsFavoritos();
	}

	/**
	 * Metodo para obtener los audios mas escuchados.
	 * 
	 * @return lista de audios mas escuchados
	 */
	// hna kanjibo audios mas escuchados
	public ArrayList<String> getAudiosMasEscuchados() {
		return estadisticasDAO.getAudiosMasEscuchados();
	}

	/**
	 * Metodo para obtener las playlists favoritas.
	 * 
	 * @return lista de playlists favoritas
	 */
	// hna kanjibo playlists favoritas
	public ArrayList<String> getPlaylistsFavoritas() {
		return estadisticasDAO.getPlaylistsFavoritas();
	}
}
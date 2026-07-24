package spotify.modelo.dao.Estadisticas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona las estadisticas de la aplicacion.
 * Permite obtener canciones, podcasts, audios y playlists favoritas.
 */
public class EstadisticasDAO {

	// hna kanjibo canciones favoritas

	/**
	 * Metodo para obtener las canciones favoritas.
	 * 
	 * @return lista de canciones favoritas
	 */
	public ArrayList<String> getCancionesFavoritas() {

		ArrayList<String> lista = new ArrayList<String>();

		String sql = "SELECT * FROM vista_canciones_favoritas";

		Connection connection = null;
		Statement statement = null;
		ResultSet rs = null;

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			statement = connection.createStatement();

			rs = statement.executeQuery(sql);

			while (rs.next()) {

				String linea = rs.getString("Musico")
						+ " - "
						+ rs.getString("Cancion")
						+ " - Likes: "
						+ rs.getInt("Likes");

				lista.add(linea);
			}

		} catch (Exception e) {

			System.out.println(
					"Error getCancionesFavoritas - "
					+ e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (statement != null)
					statement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return lista;
	}

	// hna kanjibo podcasts favoritos

	/**
	 * Metodo para obtener los podcasts favoritos.
	 * 
	 * @return lista de podcasts favoritos
	 */
	public ArrayList<String> getPodcastsFavoritos() {

		ArrayList<String> lista = new ArrayList<String>();

		String sql = "SELECT * FROM vista_podcasts_favoritos";

		Connection connection = null;
		Statement statement = null;
		ResultSet rs = null;

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			statement = connection.createStatement();

			rs = statement.executeQuery(sql);

			while (rs.next()) {

				String linea = rs.getString("Podcaster")
						+ " - "
						+ rs.getString("Podcast")
						+ " - Likes: "
						+ rs.getInt("Likes");

				lista.add(linea);
			}

		} catch (Exception e) {

			System.out.println(
					"Error getPodcastsFavoritos - "
					+ e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (statement != null)
					statement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return lista;
	}

	// hna kanjibo audios mas escuchados

	/**
	 * Metodo para obtener los audios mas escuchados.
	 * 
	 * @return lista de audios mas escuchados
	 */
	public ArrayList<String> getAudiosMasEscuchados() {

		ArrayList<String> lista = new ArrayList<String>();

		String sql = "SELECT * FROM vista_audios_mas_escuchados";

		Connection connection = null;
		Statement statement = null;
		ResultSet rs = null;

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			statement = connection.createStatement();

			rs = statement.executeQuery(sql);

			while (rs.next()) {

				String linea = rs.getString("Audio")
						+ " - "
						+ rs.getString("Tipo")
						+ " - Reproducciones: "
						+ rs.getInt("Reproducciones");

				lista.add(linea);
			}

		} catch (Exception e) {

			System.out.println(
					"Error getAudiosMasEscuchados - "
					+ e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (statement != null)
					statement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return lista;
	}

	// hna kanjibo playlists favoritas

	/**
	 * Metodo para obtener las playlists favoritas.
	 * 
	 * @return lista de playlists favoritas
	 */
	public ArrayList<String> getPlaylistsFavoritas() {

		ArrayList<String> lista = new ArrayList<String>();

		String sql = "SELECT * FROM vista_playlist_favoritas";

		Connection connection = null;
		Statement statement = null;
		ResultSet rs = null;

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			statement = connection.createStatement();

			rs = statement.executeQuery(sql);

			while (rs.next()) {

				String linea = rs.getString("Playlist")
						+ " - "
						+ rs.getString("Cliente")
						+ " - Reproducciones: "
						+ rs.getInt("TotalReproducciones");

				lista.add(linea);
			}

		} catch (Exception e) {

			System.out.println(
					"Error getPlaylistsFavoritas - "
					+ e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (statement != null)
					statement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return lista;
	}
}
package spotify.modelo.dao.cliente.podcast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import spotify.modelo.pojos.Podcast;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los podcasts en la base de datos.
 * Permite obtener los podcasts de un podcaster.
 */
public class PodcastDAO {

	/**
	 * Metodo para obtener los podcasts de un podcaster.
	 * 
	 * @param idPodcaster id del podcaster
	 * @return lista de podcasts
	 */
	public ArrayList<Podcast> getPodcastsByPodcaster(String idPodcaster) {

		// list dyal podcasts
		ArrayList<Podcast> podcasts = new ArrayList<Podcast>();

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		// kanjibo info dyal podcast mn AUDIO + PODCAST
		String sql = "SELECT a.IdAudio, a.Nombre, a.Duracion, a.Archivo, p.Colaboradores, p.IdPodcaster FROM AUDIO a INNER JOIN PODCAST p ON a.IdAudio = p.IdPodcast WHERE p.IdPodcaster = ?";

		try {

			// driver
			Class.forName(ConexionBD.DRIVER);

			// connexion
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// prepare query
			preparedStatement = connection.prepareStatement(sql);

			// id dyal podcaster
			preparedStatement.setString(1, idPodcaster);

			// execute
			resultSet = preparedStatement.executeQuery();

			// loop results
			while (resultSet.next()) {

				// object podcast
				Podcast podcast = new Podcast();

				// id audio
				podcast.setIdAudio(resultSet.getString("IdAudio"));

				// titulo podcast
				podcast.setTitulo(resultSet.getString("Nombre"));

				// duracion
				podcast.setDuracion(resultSet.getInt("Duracion"));

				// archivo
				podcast.setArchivo(resultSet.getString("Archivo"));

				// colaboradores
				podcast.setColaboradores(resultSet.getString("Colaboradores"));

				// id podcaster
				podcast.setIdPodcaster(resultSet.getString("IdPodcaster"));

				// nzido podcast l list
				podcasts.add(podcast);
			}

		} catch (Exception e) {

			System.out.println("Error PodcastDAO - " + e.getMessage());

		} finally {

			try {
				if (resultSet != null)
					resultSet.close();
			} catch (Exception e) {}

			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		// return list
		return podcasts;
	}
}
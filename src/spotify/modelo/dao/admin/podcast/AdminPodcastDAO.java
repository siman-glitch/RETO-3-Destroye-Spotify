package spotify.modelo.dao.admin.podcast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import spotify.modelo.pojos.Podcast;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los podcasts en la base de datos.
 * Permite insertar, modificar y eliminar podcasts.
 */
public class AdminPodcastDAO {

	/**
	 * Metodo para insertar un podcast nuevo.
	 * 
	 * @param podcast podcast que se quiere insertar
	 */
	// hna kanzido podcast jdida
	public void insertarPodcast(Podcast podcast) {

		Connection connection = null;
		PreparedStatement psAudio = null;
		PreparedStatement psPodcast = null;

		String sqlAudio = "INSERT INTO Audio "
				+ "(IdAudio, Nombre, Duracion, Imagen, Archivo, Tipo, NReproducciones) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		String sqlPodcast = "INSERT INTO Podcast "
				+ "(IdPodcast, Colaboradores, IdPodcaster) "
				+ "VALUES (?, ?, ?)";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanzido datos f tabla audio
			psAudio = connection.prepareStatement(sqlAudio);
			psAudio.setString(1, podcast.getIdAudio());
			psAudio.setString(2, podcast.getTitulo());
			psAudio.setInt(3, podcast.getDuracion());
			psAudio.setString(4, null);
			psAudio.setString(5, podcast.getArchivo());
			psAudio.setString(6, "PODCAST");
			psAudio.setInt(7, 0);
			psAudio.executeUpdate();

			// hna kanzido datos f tabla podcast
			psPodcast = connection.prepareStatement(sqlPodcast);
			psPodcast.setString(1, podcast.getIdAudio());
			psPodcast.setString(2, podcast.getColaboradores());
			psPodcast.setString(3, podcast.getIdPodcaster());
			psPodcast.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error insertarPodcast - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico insertarPodcast - " + e.getMessage());

		} finally {
			try {
				if (psAudio != null) psAudio.close();
			} catch (Exception e) {}

			try {
				if (psPodcast != null) psPodcast.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para modificar un podcast.
	 * 
	 * @param podcast podcast que se quiere modificar
	 */
	// hna kanmodifiw podcast
	public void modificarPodcast(Podcast podcast) {

		Connection connection = null;
		PreparedStatement psAudio = null;
		PreparedStatement psPodcast = null;

		String sqlAudio = "UPDATE Audio SET "
				+ "Nombre = ?, Duracion = ?, Archivo = ? "
				+ "WHERE IdAudio = ?";

		String sqlPodcast = "UPDATE Podcast SET "
				+ "Colaboradores = ?, IdPodcaster = ? "
				+ "WHERE IdPodcast = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmodifiw tabla audio
			psAudio = connection.prepareStatement(sqlAudio);
			psAudio.setString(1, podcast.getTitulo());
			psAudio.setInt(2, podcast.getDuracion());
			psAudio.setString(3, podcast.getArchivo());
			psAudio.setString(4, podcast.getIdAudio());
			psAudio.executeUpdate();

			// hna kanmodifiw tabla podcast
			psPodcast = connection.prepareStatement(sqlPodcast);
			psPodcast.setString(1, podcast.getColaboradores());
			psPodcast.setString(2, podcast.getIdPodcaster());
			psPodcast.setString(3, podcast.getIdAudio());
			psPodcast.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error modificarPodcast - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico modificarPodcast - " + e.getMessage());

		} finally {
			try {
				if (psAudio != null) psAudio.close();
			} catch (Exception e) {}

			try {
				if (psPodcast != null) psPodcast.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para eliminar un podcast.
	 * 
	 * @param idPodcast id del podcast que se quiere eliminar
	 */
	// hna kanmse7o podcast
	public void eliminarPodcast(String idPodcast) {

		Connection connection = null;
		PreparedStatement psPodcast = null;
		PreparedStatement psAudio = null;

		String sqlPodcast = "DELETE FROM Podcast WHERE IdPodcast = ?";
		String sqlAudio = "DELETE FROM Audio WHERE IdAudio = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmse7o mn tabla podcast lwla
			psPodcast = connection.prepareStatement(sqlPodcast);
			psPodcast.setString(1, idPodcast);
			psPodcast.executeUpdate();

			// hna kanmse7o mn tabla audio
			psAudio = connection.prepareStatement(sqlAudio);
			psAudio.setString(1, idPodcast);
			psAudio.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error eliminarPodcast - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico eliminarPodcast - " + e.getMessage());

		} finally {
			try {
				if (psPodcast != null) psPodcast.close();
			} catch (Exception e) {}

			try {
				if (psAudio != null) psAudio.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}
}
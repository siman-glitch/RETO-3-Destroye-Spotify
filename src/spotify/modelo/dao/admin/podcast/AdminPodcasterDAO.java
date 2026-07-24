package spotify.modelo.dao.admin.podcast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import spotify.modelo.pojos.Podcaster;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los podcasters en la base de datos.
 * Permite insertar, modificar y eliminar podcasters.
 */
public class AdminPodcasterDAO {

	/**
	 * Metodo para insertar un podcaster nuevo.
	 * 
	 * @param podcaster podcaster que se quiere insertar
	 */
	// hna kanzido podcaster jdida
	public void insertarPodcaster(Podcaster podcaster) {

		Connection connection = null;
		PreparedStatement psArtista = null;
		PreparedStatement psPodcaster = null;

		String sqlArtista = "INSERT INTO Artista "
				+ "(IdArtista, NombreArtistico, Imagen, Genero, Descripcion) "
				+ "VALUES (?, ?, ?, ?, ?)";

		String sqlPodcaster = "INSERT INTO Podcaster "
				+ "(IdPodcaster) VALUES (?)";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanzido f tabla artista
			psArtista = connection.prepareStatement(sqlArtista);
			psArtista.setString(1, podcaster.getIdArtista());
			psArtista.setString(2, podcaster.getNombreArtista());
			psArtista.setString(3, podcaster.getImagen());
			psArtista.setString(4, "Podcast");
			psArtista.setString(5, podcaster.getDescripcion());
			psArtista.executeUpdate();

			// hna kanzido f tabla podcaster
			psPodcaster = connection.prepareStatement(sqlPodcaster);
			psPodcaster.setString(1, podcaster.getIdArtista());
			psPodcaster.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error insertarPodcaster - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico insertarPodcaster - " + e.getMessage());

		} finally {
			try {
				if (psArtista != null) psArtista.close();
			} catch (Exception e) {}

			try {
				if (psPodcaster != null) psPodcaster.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para modificar un podcaster.
	 * 
	 * @param podcaster podcaster que se quiere modificar
	 */
	// hna kanmodifiw podcaster
	public void modificarPodcaster(Podcaster podcaster) {

		Connection connection = null;
		PreparedStatement psArtista = null;

		String sqlArtista = "UPDATE Artista SET "
				+ "NombreArtistico = ?, Imagen = ?, Genero = ?, Descripcion = ? "
				+ "WHERE IdArtista = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmodifiw datos f tabla artista
			psArtista = connection.prepareStatement(sqlArtista);
			psArtista.setString(1, podcaster.getNombreArtista());
			psArtista.setString(2, podcaster.getImagen());
			psArtista.setString(3, "Podcast");
			psArtista.setString(4, podcaster.getDescripcion());
			psArtista.setString(5, podcaster.getIdArtista());
			psArtista.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error modificarPodcaster - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico modificarPodcaster - " + e.getMessage());

		} finally {
			try {
				if (psArtista != null) psArtista.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para eliminar un podcaster.
	 * 
	 * @param idPodcaster id del podcaster que se quiere eliminar
	 */
	// hna kanmse7o podcaster
	public void eliminarPodcaster(String idPodcaster) {

		Connection connection = null;
		PreparedStatement psPodcaster = null;
		PreparedStatement psArtista = null;

		String sqlPodcaster = "DELETE FROM Podcaster WHERE IdPodcaster = ?";
		String sqlArtista = "DELETE FROM Artista WHERE IdArtista = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmse7o mn tabla podcaster lwla
			psPodcaster = connection.prepareStatement(sqlPodcaster);
			psPodcaster.setString(1, idPodcaster);
			psPodcaster.executeUpdate();

			// hna kanmse7o mn tabla artista
			psArtista = connection.prepareStatement(sqlArtista);
			psArtista.setString(1, idPodcaster);
			psArtista.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error eliminarPodcaster - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico eliminarPodcaster - " + e.getMessage());

		} finally {
			try {
				if (psPodcaster != null) psPodcaster.close();
			} catch (Exception e) {}

			try {
				if (psArtista != null) psArtista.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}
}
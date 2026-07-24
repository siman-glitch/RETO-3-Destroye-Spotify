package spotify.modelo.dao.admin.music;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import spotify.modelo.pojos.Cancion;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona las canciones en la base de datos.
 * Permite insertar, modificar y eliminar canciones.
 */
public class AdminCancionDAO {

	/**
	 * Metodo para insertar una cancion nueva.
	 * 
	 * @param cancion cancion que se quiere insertar
	 */
	// hna kanzido canción jdida
	public void insertarCancion(Cancion cancion) {

		Connection connection = null;
		PreparedStatement psAudio = null;
		PreparedStatement psCancion = null;

		String sqlAudio = "INSERT INTO Audio "
				+ "(IdAudio, Nombre, Duracion, Imagen, Archivo, Tipo, NReproducciones) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		String sqlCancion = "INSERT INTO Cancion "
				+ "(IdCancion, IdAlbum, ArtistasInvitados) "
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
			psAudio.setString(1, cancion.getIdAudio());
			psAudio.setString(2, cancion.getTitulo());
			psAudio.setInt(3, cancion.getDuracion());
			psAudio.setString(4, null);
			psAudio.setString(5, cancion.getArchivo());
			psAudio.setString(6, "CANCION");
			psAudio.setInt(7, 0);
			psAudio.executeUpdate();

			// hna kanzido datos f tabla cancion
			psCancion = connection.prepareStatement(sqlCancion);
			psCancion.setString(1, cancion.getIdAudio());
			psCancion.setString(2, cancion.getAlbum().getIdAlbum());
			psCancion.setString(3, null);
			psCancion.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error insertarCancion - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico insertarCancion - " + e.getMessage());

		} finally {
			try {
				if (psAudio != null) psAudio.close();
			} catch (Exception e) {}

			try {
				if (psCancion != null) psCancion.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para modificar una cancion.
	 * 
	 * @param cancion cancion que se quiere modificar
	 */
	// hna kanmodifiw canción
	public void modificarCancion(Cancion cancion) {

		Connection connection = null;
		PreparedStatement psAudio = null;
		PreparedStatement psCancion = null;

		String sqlAudio = "UPDATE Audio SET "
				+ "Nombre = ?, Duracion = ?, Archivo = ? "
				+ "WHERE IdAudio = ?";

		String sqlCancion = "UPDATE Cancion SET "
				+ "IdAlbum = ? "
				+ "WHERE IdCancion = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmodifiw tabla audio
			psAudio = connection.prepareStatement(sqlAudio);
			psAudio.setString(1, cancion.getTitulo());
			psAudio.setInt(2, cancion.getDuracion());
			psAudio.setString(3, cancion.getArchivo());
			psAudio.setString(4, cancion.getIdAudio());
			psAudio.executeUpdate();

			// hna kanmodifiw tabla cancion
			psCancion = connection.prepareStatement(sqlCancion);
			psCancion.setString(1, cancion.getAlbum().getIdAlbum());
			psCancion.setString(2, cancion.getIdAudio());
			psCancion.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error modificarCancion - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico modificarCancion - " + e.getMessage());

		} finally {
			try {
				if (psAudio != null) psAudio.close();
			} catch (Exception e) {}

			try {
				if (psCancion != null) psCancion.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para eliminar una cancion.
	 * 
	 * @param idCancion id de la cancion que se quiere eliminar
	 */
	// hna kanmse7o canción
	public void eliminarCancion(String idCancion) {

		Connection connection = null;
		PreparedStatement psCancion = null;
		PreparedStatement psAudio = null;

		String sqlCancion = "DELETE FROM Cancion WHERE IdCancion = ?";
		String sqlAudio = "DELETE FROM Audio WHERE IdAudio = ?";

		try {
			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmse7o men tabla cancion lwla
			psCancion = connection.prepareStatement(sqlCancion);
			psCancion.setString(1, idCancion);
			psCancion.executeUpdate();

			// hna kanmse7o men tabla audio
			psAudio = connection.prepareStatement(sqlAudio);
			psAudio.setString(1, idCancion);
			psAudio.executeUpdate();

		} catch (SQLException sqle) {
			System.out.println("Error eliminarCancion - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico eliminarCancion - " + e.getMessage());

		} finally {
			try {
				if (psCancion != null) psCancion.close();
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
package spotify.modelo.dao.admin.music;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import spotify.modelo.pojos.Album;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los albumes en la base de datos.
 * Permite insertar, modificar y eliminar albumes.
 */
public class AdminAlbumDAO {

	/**
	 * Metodo para insertar un album nuevo.
	 * 
	 * @param album album que se quiere insertar
	 */
	// hna kanzido album jdida f BBDD
	public void insertarAlbum(Album album) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "INSERT INTO Album "
				+ "(IdAlbum, Titulo, Genero, Anio, Imagen, IdMusico) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, album.getIdAlbum());
			ps.setString(2, album.getTitulo());
			ps.setString(3, album.getGenero());
			ps.setInt(4, album.getAnioPublicacion());
			ps.setString(5, album.getImagen());

			// hna kan7to id musico
			ps.setString(6, album.getIdMusico());

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error insertarAlbum - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico insertarAlbum - " + e.getMessage());

		} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para modificar un album.
	 * 
	 * @param album album que se quiere modificar
	 */
	// hna kanmodifiw album li kayna f BBDD
	public void modificarAlbum(Album album) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "UPDATE Album SET "
				+ "Titulo = ?, Genero = ?, Anio = ?, Imagen = ?, IdMusico = ? "
				+ "WHERE IdAlbum = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, album.getTitulo());
			ps.setString(2, album.getGenero());
			ps.setInt(3, album.getAnioPublicacion());
			ps.setString(4, album.getImagen());

			// hna kan7to id musico
			ps.setString(5, album.getIdMusico());

			ps.setString(6, album.getIdAlbum());

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error modificarAlbum - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico modificarAlbum - " + e.getMessage());

		} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para eliminar un album.
	 * 
	 * @param idAlbum id del album que se quiere eliminar
	 */
	// hna kanmse7o album mn BBDD
	public void eliminarAlbum(String idAlbum) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "DELETE FROM Album WHERE IdAlbum = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, idAlbum);

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error eliminarAlbum - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico eliminarAlbum - " + e.getMessage());

		} finally {

			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}
}
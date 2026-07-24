package spotify.modelo.dao.admin.music;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import spotify.modelo.pojos.Musico;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los artistas en la base de datos.
 * Permite insertar, modificar y eliminar artistas.
 */
public class AdminArtistaDAO {

	/**
	 * Metodo para insertar un artista nuevo.
	 * 
	 * @param musico artista que se quiere insertar
	 */
	// hna kanzido artista jdida
	public void insertarArtista(Musico musico) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "INSERT INTO Artista "
				+ "(IdArtista, NombreArtistico, Imagen, Genero, Descripcion) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, musico.getIdArtista());
			ps.setString(2, musico.getNombreArtista());
			ps.setString(3, musico.getImagen());
			ps.setString(4, musico.getGenero());
			ps.setString(5, musico.getDescripcion());

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error insertarArtista - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico insertarArtista - " + e.getMessage());

		} finally {

			try {
				if (ps != null) ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para modificar un artista.
	 * 
	 * @param musico artista que se quiere modificar
	 */
	// hna kanmodifiw artista
	public void modificarArtista(Musico musico) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "UPDATE Artista SET "
				+ "NombreArtistico = ?, Imagen = ?, Genero = ?, Descripcion = ? "
				+ "WHERE IdArtista = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, musico.getNombreArtista());
			ps.setString(2, musico.getImagen());
			ps.setString(3, musico.getGenero());
			ps.setString(4, musico.getDescripcion());
			ps.setString(5, musico.getIdArtista());

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error modificarArtista - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico modificarArtista - " + e.getMessage());

		} finally {

			try {
				if (ps != null) ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}

	/**
	 * Metodo para eliminar un artista.
	 * 
	 * @param idArtista id del artista que se quiere eliminar
	 */
	// hna kanmse7o artista
	public void eliminarArtista(String idArtista) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql = "DELETE FROM Artista WHERE IdArtista = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, idArtista);

			ps.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error eliminarArtista - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico eliminarArtista - " + e.getMessage());

		} finally {

			try {
				if (ps != null) ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}
	}
}
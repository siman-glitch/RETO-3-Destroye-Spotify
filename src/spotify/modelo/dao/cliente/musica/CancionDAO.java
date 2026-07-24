package spotify.modelo.dao.cliente.musica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import spotify.modelo.pojos.Cancion;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona las canciones en la base de datos.
 * Permite obtener las canciones de un album.
 */
public class CancionDAO {

	/**
	 * Metodo para obtener las canciones de un album.
	 * 
	 * @param idAlbum id del album
	 * @return lista de canciones
	 */
	public ArrayList<Cancion> getCanciones(String idAlbum) {

		// list dyal canciones
		ArrayList<Cancion> canciones = new ArrayList<Cancion>();

		// query
		String sql = "SELECT * FROM Audio a "
				+ "JOIN Cancion c "
				+ "ON a.IdAudio = c.IdCancion "
				+ "WHERE c.IdAlbum = ?";

		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;

		try {

			// load driver
			Class.forName(ConexionBD.DRIVER);

			// connection
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// prepare statement
			statement = connection.prepareStatement(sql);

			// remplacer ?
			statement.setString(1, idAlbum);

			// execute query
			resultSet = statement.executeQuery();

			// parcourir resultats
			while (resultSet.next()) {

				// créer objet cancion
				Cancion cancion = new Cancion();

				// id audio
				cancion.setIdAudio(
						resultSet.getString("IdAudio"));

				// titre
				cancion.setTitulo(
						resultSet.getString("Nombre"));

				// durée
				cancion.setDuracion(
						resultSet.getInt("Duracion"));

				// archivo
				cancion.setArchivo(
						resultSet.getString("Archivo"));

				// ajouter à la liste
				canciones.add(cancion);
			}

		} catch (SQLException sqle) {

			System.out.println(
					"Error BBDD - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println(
					"Error general - " + e.getMessage());

		} finally {

			try {
				if (resultSet != null)
					resultSet.close();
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

		return canciones;
	}
}
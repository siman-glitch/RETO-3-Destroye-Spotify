package spotify.modelo.dao.cliente.podcast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import spotify.modelo.pojos.Podcaster;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los podcasters en la base de datos.
 * Permite obtener todos los podcasters registrados.
 */
public class PodcasterDAO {

	/**
	 * Metodo para obtener todos los podcasters.
	 * 
	 * @return lista de podcasters
	 */
	public ArrayList<Podcaster> getPodcasters() {

		// liste li ghadi nrj3o
		ArrayList<Podcaster> podcasters = new ArrayList<Podcaster>();

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		// hna kanjibo podcaster + info dyalo mn artista
		String sql = "SELECT a.* FROM ARTISTA a INNER JOIN PODCASTER p ON a.IdArtista = p.IdPodcaster";

		try {

			// driver
			Class.forName(ConexionBD.DRIVER);

			// connexion
			connection = DriverManager.getConnection(ConexionBD.URL, ConexionBD.USER, ConexionBD.PASS);

			// prepare query
			preparedStatement = connection.prepareStatement(sql);

			// execute query
			resultSet = preparedStatement.executeQuery();

			// ndoro 3la results
			while (resultSet.next()) {

				// object podcaster
				Podcaster podcaster = new Podcaster();

				// id
				podcaster.setIdArtista(resultSet.getString("IdArtista"));

				// name
				podcaster.setNombreArtista(resultSet.getString("NombreArtistico"));

				// image
				podcaster.setImagen(resultSet.getString("Imagen"));

				// description
				podcaster.setDescripcion(resultSet.getString("Descripcion"));

				// nzido l list
				podcasters.add(podcaster);
			}

		} catch (Exception e) {

			System.out.println("Error PodcasterDAO - " + e.getMessage());

		} finally {

			try {
				if (resultSet != null) resultSet.close();
			} catch (Exception e) {}

			try {
				if (preparedStatement != null) preparedStatement.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}

		// return list
		return podcasters;
	}
}
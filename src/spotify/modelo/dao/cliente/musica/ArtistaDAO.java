package spotify.modelo.dao.cliente.musica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import spotify.modelo.pojos.Musico;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los artistas en la base de datos.
 * Permite obtener los musicos registrados.
 */
public class ArtistaDAO {

	/**
	 * Metodo para obtener todos los musicos.
	 * 
	 * @return lista de musicos
	 */
	public ArrayList<Musico> getMusicos() {

		// list khawya dyal musicos
		ArrayList<Musico> musicos = new ArrayList<Musico>();

		// query SQL
		String sql = "SELECT * FROM Artista "
				+ "WHERE Genero != ?";

		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet resultSet = null;

		try {

			// charger driver
			Class.forName(ConexionBD.DRIVER);

			// ouvrir connexion
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// préparer requête
			statement = connection.prepareStatement(sql);

			// remplacer ?
			statement.setString(1, "Podcast");

			// exécuter query
			resultSet = statement.executeQuery();

			// parcourir résultats
			while (resultSet.next()) {

				// créer objet Musico
				Musico musico = new Musico();

				// id artista
				musico.setIdArtista(
						resultSet.getString("IdArtista"));

				// nombre artístico
				musico.setNombreArtista(
						resultSet.getString("NombreArtistico"));

				// image
				musico.setImagen(
						resultSet.getString("Imagen"));

				// genre
				musico.setGenero(
						resultSet.getString("Genero"));

				// description
				musico.setDescripcion(
						resultSet.getString("Descripcion"));

				// ajouter à la liste
				musicos.add(musico);
			}

		} catch (SQLException sqle) {

			System.out.println(
					"Erreur BDD : " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println(
					"Erreur générale : " + e.getMessage());

		} finally {

			// fermer resultSet
			try {
				if (resultSet != null)
					resultSet.close();
			} catch (Exception e) {}

			// fermer statement
			try {
				if (statement != null)
					statement.close();
			} catch (Exception e) {}

			// fermer connexion
			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		// retourner liste
		return musicos;
	}
}
package spotify.modelo.dao.cliente.musica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import spotify.modelo.pojos.Album;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los albumes del cliente en la base de datos.
 * Permite obtener albumes y contar canciones.
 */
public class AlbumDAO {

	/**
	 * Metodo para obtener los albumes de un musico.
	 * 
	 * @param idMusico id del musico
	 * @return lista de albumes del musico
	 */
	public ArrayList<Album> getAlbumesPorMusico(String idMusico) {

		// hna list khawya ghadi n3emroha b albums
		ArrayList<Album> albumes = new ArrayList<Album>();

		// hna kanjibo albums dyal musico wa7d
		String sql = "SELECT * FROM album WHERE IdMusico = ?";

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		try {
			// hna kanloadiw driver dyal mysql
			Class.forName(ConexionBD.DRIVER);

			// hna kan7ello connection m3a BBDD
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanwajdo query
			preparedStatement = connection.prepareStatement(sql);

			// hna kan3tiw value l ?
			preparedStatement.setString(1, idMusico);

			// hna kanexecutiw query
			resultSet = preparedStatement.executeQuery();

			// hna kandoro 3la albums li l9ina
			while (resultSet.next()) {

				Album album = new Album();

				album.setIdAlbum(resultSet.getString("IdAlbum"));
				album.setTitulo(resultSet.getString("Titulo"));
				album.setAnioPublicacion(resultSet.getInt("Anio"));
				album.setGenero(resultSet.getString("Genero"));
				album.setImagen(resultSet.getString("Imagen"));
				album.setIdMusico(resultSet.getString("IdMusico"));

				albumes.add(album);
			}

		} catch (SQLException sqle) {
			System.out.println("Error con la BBDD - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico - " + e.getMessage());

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

		return albumes;
	}
	
	
	/**
	 * Metodo para contar las canciones de un album.
	 * 
	 * @param idAlbum id del album
	 * @return numero total de canciones
	 */
	public int contarCanciones(String idAlbum) {

	    int total = 0;

	    String sql = "SELECT COUNT(*) AS total "
	            + "FROM Cancion "
	            + "WHERE IdAlbum = ?";

	    Connection connection = null;
	    PreparedStatement preparedStatement = null;
	    ResultSet resultSet = null;

	    try {

	        Class.forName(ConexionBD.DRIVER);

	        connection = DriverManager.getConnection(
	                ConexionBD.URL,
	                ConexionBD.USER,
	                ConexionBD.PASS
	        );

	        preparedStatement = connection.prepareStatement(sql);

	        preparedStatement.setString(1, idAlbum);

	        resultSet = preparedStatement.executeQuery();

	        if (resultSet.next()) {
	            total = resultSet.getInt("total");
	        }

	    } catch (SQLException sqle) {
	        System.out.println("Error con la BBDD - " + sqle.getMessage());

	    } catch (Exception e) {
	        System.out.println("Error generico - " + e.getMessage());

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

	    return total;
	}}
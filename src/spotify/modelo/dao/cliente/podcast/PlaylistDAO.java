package spotify.modelo.dao.cliente.podcast;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import spotify.modelo.pojos.Audio;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Playlist;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona las playlists en la base de datos.
 * Permite insertar, borrar y obtener playlists y canciones.
 */
public class PlaylistDAO {

	// =========================
	// INSERT PLAYLIST
	// =========================

	/**
	 * Metodo para insertar una playlist.
	 * 
	 * @param playlist playlist que se quiere insertar
	 */
	public void insertPlaylist(Playlist playlist) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		String sql =
				"INSERT INTO playlist " +
				"(Titulo, FechaCreacion, IdCliente) " +
				"VALUES (?, ?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			preparedStatement = connection.prepareStatement(sql);

			preparedStatement.setString(1, playlist.getTitulo());

			preparedStatement.setDate(
					2,
					java.sql.Date.valueOf(playlist.getFechaCreacion())
			);

			preparedStatement.setInt(3, playlist.getIdCleinte());

			preparedStatement.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error con la BBDD - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico - " + e.getMessage());

		} finally {

			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	// =========================
	// INSERT FAVORITO
	// =========================

	/**
	 * Metodo para insertar una cancion en favoritos.
	 * 
	 * @param playlist playlist favorita
	 * @param cancion cancion que se quiere insertar
	 */
	public void insertPlayFavorita(Playlist playlist, Cancion cancion) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		String sql =
				"INSERT INTO favoritos " +
				"(IdCliente, IdAudio) " +
				"VALUES (?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			preparedStatement = connection.prepareStatement(sql);

			preparedStatement.setInt(1, playlist.getIdCleinte());

			preparedStatement.setString(
					2,
					cancion.getIdAudio()
			);

			preparedStatement.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error con la BBDD - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico - " + e.getMessage());

		} finally {

			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	// =========================
	// INSERT FAVORITO AUDIO
	// =========================

	/**
	 * Metodo para insertar un audio en favoritos.
	 * 
	 * @param idCliente id del cliente
	 * @param audio audio que se quiere insertar
	 */
	public void insertFavorito(int idCliente, Audio audio) {

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		String sql =
				"INSERT INTO favoritos " +
				"(IdCliente, IdAudio) VALUES (?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			preparedStatement = connection.prepareStatement(sql);

			preparedStatement.setInt(1, idCliente);

			preparedStatement.setString(
					2,
					audio.getIdAudio()
			);

			preparedStatement.executeUpdate();

		} catch (SQLException sqle) {

			System.out.println("Error con la BBDD - " + sqle.getMessage());

		} catch (Exception e) {

			System.out.println("Error generico - " + e.getMessage());

		} finally {

			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	// =========================
	// GET PLAYLISTS CLIENTE
	// =========================

	/**
	 * Metodo para obtener las playlists de un cliente.
	 * 
	 * @param idCliente id del cliente
	 * @return lista de playlists
	 */
	public ArrayList<Playlist> getPlaylistsPorCliente(int idCliente) {

		ArrayList<Playlist> playlists = new ArrayList<Playlist>();

		String sql =
				"SELECT * FROM playlist " +
				"WHERE IdCliente = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement preparedStatement =
					connection.prepareStatement(sql);

			preparedStatement.setInt(1, idCliente);

			ResultSet resultSet =
					preparedStatement.executeQuery();

			while (resultSet.next()) {

				Playlist playlist = new Playlist();

				playlist.setIdPlaylist(
						resultSet.getInt("IdPlaylist")
				);

				playlist.setTitulo(
						resultSet.getString("Titulo")
				);

				playlist.setFechaCreacion(
						resultSet.getDate("FechaCreacion").toLocalDate()
				);

				playlist.setIdCleinte(
						resultSet.getInt("IdCliente")
				);

				playlists.add(playlist);
			}

			resultSet.close();
			preparedStatement.close();
			connection.close();

		} catch (Exception e) {

			System.out.println(
					"Error getPlaylistsPorCliente - " +
					e.getMessage()
			);
		}

		return playlists;
	}

	// =========================
	// DELETE PLAYLIST
	// =========================

	/**
	 * Metodo para borrar una playlist por titulo.
	 * 
	 * @param idCliente id del cliente
	 * @param titulo titulo de la playlist
	 * @return true si se ha borrado correctamente
	 */
	public boolean deletePlaylistPorTitulo(
			int idCliente,
			String titulo
	) {

		String sql =
				"DELETE FROM playlist " +
				"WHERE IdCliente = ? AND Titulo = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps =
					connection.prepareStatement(sql);

			ps.setInt(1, idCliente);

			ps.setString(2, titulo);

			int filas = ps.executeUpdate();

			ps.close();
			connection.close();

			return filas > 0;

		} catch (Exception e) {

			System.out.println(
					"Error deletePlaylistPorTitulo - " +
					e.getMessage()
			);

			return false;
		}
	}

	// =========================
	// GET PLAYLIST POR TITULO
	// =========================

	/**
	 * Metodo para obtener una playlist por titulo.
	 * 
	 * @param idCliente id del cliente
	 * @param titulo titulo de la playlist
	 * @return playlist encontrada
	 */
	public Playlist getPlaylistPorTitulo(
			int idCliente,
			String titulo
	) {

		Playlist playlist = null;

		String sql =
				"SELECT * FROM playlist " +
				"WHERE IdCliente = ? AND Titulo = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps =
					connection.prepareStatement(sql);

			// hna kan7to id dyal cliente
			ps.setInt(1, idCliente);

			// hna kan7to titulo dyal playlist
			ps.setString(2, titulo);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				// hna ila l9ina playlist
				playlist = new Playlist();

				playlist.setIdPlaylist(
						rs.getInt("IdPlaylist")
				);

				playlist.setTitulo(
						rs.getString("Titulo")
				);

				playlist.setFechaCreacion(
						rs.getDate("FechaCreacion").toLocalDate()
				);

				playlist.setIdCleinte(
						rs.getInt("IdCliente")
				);
			}

			rs.close();
			ps.close();
			connection.close();

		} catch (Exception e) {

			System.out.println(
					"Error getPlaylistPorTitulo - " +
					e.getMessage()
			);
		}

		return playlist;
	}

	// =========================
	// GET CANCIONES PLAYLIST
	// =========================

	/**
	 * Metodo para obtener los nombres de canciones de una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @return lista de nombres de canciones
	 */
	public ArrayList<String> getCancionesDePlaylist(
			int idPlaylist
	) {

		ArrayList<String> canciones =
				new ArrayList<String>();

		String sql =
				"SELECT a.Nombre AS TituloCancion " +
				"FROM playlist_canciones pc " +
				"INNER JOIN audio a " +
				"ON pc.IdCancion = a.IdAudio " +
				"WHERE pc.IdPlaylist = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps =
					connection.prepareStatement(sql);

			// hna kan7to id dyal playlist
			ps.setInt(1, idPlaylist);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				// hna kanzido titulo dyal cancion l lista
				canciones.add(
						rs.getString("TituloCancion")
				);
			}

			rs.close();
			ps.close();
			connection.close();

		} catch (Exception e) {

			System.out.println(
					"Error getCancionesDePlaylist - " +
					e.getMessage()
			);
		}

		return canciones;
	}

	// =========================
	// INSERT CANCION PLAYLIST
	// =========================

	/**
	 * Metodo para insertar una cancion en una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 */
	public void insertarCancionEnPlaylist(
			int idPlaylist,
			String idCancion
	) {

		String sql =
				"INSERT INTO playlist_canciones " +
				"(IdPlaylist, IdCancion, FechaPlaylistCancion) " +
				"VALUES (?, ?, CURDATE())";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection con = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps =
					con.prepareStatement(sql);

			ps.setInt(1, idPlaylist);

			ps.setString(2, idCancion);

			ps.executeUpdate();

			ps.close();
			con.close();

		} catch (Exception e) {

			System.out.println(
					"Error insertarCancionEnPlaylist - " +
					e.getMessage()
			);
		}
	}

	// =========================
	// BORRAR PLAYLISTS CLIENTE
	// =========================

	/**
	 * Metodo para borrar todas las playlists de un cliente.
	 * 
	 * @param idCliente id del cliente
	 */
	public void borrarPlaylistsCliente(int idCliente) {

		Connection connection = null;

		PreparedStatement psCanciones = null;

		PreparedStatement psPlaylist = null;

		String sqlCanciones =
				"DELETE FROM playlist_canciones " +
				"WHERE IdPlaylist IN " +
				"(SELECT IdPlaylist FROM playlist WHERE IdCliente = ?)";

		String sqlPlaylist =
				"DELETE FROM playlist WHERE IdCliente = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanmse7o canciones
			psCanciones =
					connection.prepareStatement(sqlCanciones);

			psCanciones.setInt(1, idCliente);

			psCanciones.executeUpdate();

			// hna kanmse7o playlists
			psPlaylist =
					connection.prepareStatement(sqlPlaylist);

			psPlaylist.setInt(1, idCliente);

			psPlaylist.executeUpdate();

		} catch (Exception e) {

			System.out.println(
					"Error borrarPlaylistsCliente - " +
					e.getMessage()
			);

		} finally {

			try {
				if (psCanciones != null)
					psCanciones.close();
			} catch (Exception e) {}

			try {
				if (psPlaylist != null)
					psPlaylist.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}

	// =========================
	// INSERT PLAYLIST Y DEVOLVER ID
	// =========================

	/**
	 * Metodo para insertar una playlist y devolver su id.
	 * 
	 * @param playlist playlist que se quiere insertar
	 * @return id de la playlist creada
	 */
	public int insertarPlaylistYDevolverId(
			Playlist playlist
	) {

		int idPlaylist = 0;

		Connection connection = null;

		PreparedStatement ps = null;

		ResultSet rs = null;

		String sql =
				"INSERT INTO playlist " +
				"(Titulo, FechaCreacion, IdCliente) " +
				"VALUES (?, ?, ?)";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanakhdo id auto increment
			ps = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);

			ps.setString(1, playlist.getTitulo());

			ps.setDate(
					2,
					java.sql.Date.valueOf(
							playlist.getFechaCreacion()
					)
			);

			ps.setInt(
					3,
					playlist.getIdCleinte()
			);

			ps.executeUpdate();

			// hna kanjibo id li tsawb
			rs = ps.getGeneratedKeys();

			if (rs.next()) {
				idPlaylist = rs.getInt(1);
			}

		} catch (Exception e) {

			System.out.println(
					"Error insertarPlaylistYDevolverId - " +
					e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return idPlaylist;
	}

	// =========================
	// GET ID AUDIO POR NOMBRE
	// =========================

	/**
	 * Metodo para obtener el id de un audio por su nombre.
	 * 
	 * @param nombreCancion nombre del audio
	 * @return id del audio
	 */
	public String getIdAudioPorNombre(
			String nombreCancion
	) {

		String idAudio = null;

		Connection connection = null;

		PreparedStatement ps = null;

		ResultSet rs = null;

		String sql =
				"SELECT IdAudio FROM audio " +
				"WHERE Nombre = ? LIMIT 1";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, nombreCancion);

			rs = ps.executeQuery();

			if (rs.next()) {

				idAudio = rs.getString("IdAudio");
			}

		} catch (Exception e) {

			System.out.println(
					"Error getIdAudioPorNombre - " +
					e.getMessage()
			);

		} finally {

			try {
				if (rs != null)
					rs.close();
			} catch (Exception e) {}

			try {
				if (ps != null)
					ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		return idAudio;
	}
	
	
	/**
	 * Metodo para contar las playlists de un cliente.
	 * Sirve para controlar el limite de clientes FREE.
	 * 
	 * @param idCliente id del cliente
	 * @return numero total de playlists
	 */
	// hna kan7sbo ch7al mn playlist 3ndo cliente
	// had method ghadi nst3mloha bach ncontroliw limite dyal FREE
	public int contarPlaylistsCliente(int idCliente) {

		int total = 0;

		String sql =
				"SELECT COUNT(*) AS Total " +
				"FROM playlist " +
				"WHERE IdCliente = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps =
					connection.prepareStatement(sql);

			// hna kan7to id dyal cliente
			ps.setInt(1, idCliente);

			ResultSet rs = ps.executeQuery();

			// hna kanjibo total dyal playlists
			if (rs.next()) {

				total = rs.getInt("Total");
			}

			rs.close();
			ps.close();
			connection.close();

		} catch (Exception e) {

			System.out.println(
					"Error contarPlaylistsCliente - " +
					e.getMessage()
			);
		}

		return total;
	}
	
	/**
	 * Metodo para borrar una cancion de una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 */
	// hna kanmse7o canción mn playlist
	public void borrarCancionDePlaylist(int idPlaylist, String idCancion) {

		Connection connection = null;
		PreparedStatement ps = null;

		String sql =
				"DELETE FROM playlist_canciones " +
				"WHERE IdPlaylist = ? AND IdCancion = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setInt(1, idPlaylist);
			ps.setString(2, idCancion);

			ps.executeUpdate();

		} catch (Exception e) {

			System.out.println("Error borrarCancionDePlaylist - " + e.getMessage());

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
	 * Metodo para obtener las canciones de una playlist como objetos.
	 * 
	 * @param idPlaylist id de la playlist
	 * @return lista de canciones
	 */
	// hna kanjibo canciones dyal playlist
	public ArrayList<Cancion> getCancionesObjetosDePlaylist(int idPlaylist) {

		ArrayList<Cancion> canciones = new ArrayList<Cancion>();

		String sql =
				"SELECT a.IdAudio, a.Nombre, a.Duracion " +
				"FROM playlist_canciones pc " +
				"INNER JOIN audio a ON pc.IdCancion = a.IdAudio " +
				"WHERE pc.IdPlaylist = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			Connection connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			PreparedStatement ps = connection.prepareStatement(sql);

			ps.setInt(1, idPlaylist);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Cancion cancion = new Cancion();

				cancion.setIdAudio(rs.getString("IdAudio"));
				cancion.setTitulo(rs.getString("Nombre"));
				cancion.setDuracion(rs.getInt("Duracion"));

				canciones.add(cancion);
			}

			rs.close();
			ps.close();
			connection.close();

		} catch (Exception e) {

			System.out.println("Error getCancionesObjetosDePlaylist - " + e.getMessage());
		}

		return canciones;
	}
}
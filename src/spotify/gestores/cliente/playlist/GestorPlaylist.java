package spotify.gestores.cliente.playlist;

import java.util.ArrayList;

import spotify.modelo.dao.cliente.playlist.PlaylistDAO;
import spotify.modelo.interfaces.Exportable;
import spotify.modelo.pojos.Audio;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Playlist;

/**
 * Esta clase gestiona las playlists del cliente.
 * Permite crear, borrar, modificar y consultar playlists.
 */
public class GestorPlaylist  {

	// dao
	private PlaylistDAO playlistDAO;

	/**
	 * Constructor del gestor de playlists.
	 * Inicializa el DAO de playlists.
	 */
	// constructor
	public GestorPlaylist() {

		playlistDAO = new PlaylistDAO();
	}

	/**
	 * Metodo para anadir una playlist.
	 * 
	 * @param playlist playlist que se quiere anadir
	 */
	// ajouter playlist
	public void anadirPlaylist(Playlist playlist) {

		// insert f database
		playlistDAO.insertPlaylist(playlist);
	}

	/**
	 * Metodo para anadir una cancion a la playlist de favoritos.
	 * 
	 * @param playlist playlist de favoritos
	 * @param cancion cancion que se quiere anadir
	 */
	// ajouter playlist favoritos
	public void anadirPlayFavourite(Playlist playlist,Cancion cancion) {

		// insert f database
		playlistDAO.insertPlayFavorita(playlist, cancion);
	}

	/**
	 * Metodo para crear una playlist nueva y devolverla.
	 * Comprueba si el cliente FREE ya tiene el limite de playlists.
	 * 
	 * @param idCliente id del cliente
	 * @param tipoCliente tipo del cliente
	 * @param titulo titulo de la playlist
	 * @return playlist creada o null si no se puede crear
	 */
	// hna kancreiw playlist jdida w kanrj3oha
	// kancheckiw wach cliente FREE ola PREMIUM
	// ila FREE w 3ndo 3 playlists ma nkhlliwch ycrea playlist jdida
	public Playlist crearPlaylistYDevolver(int idCliente, String tipoCliente, String titulo) {

		// hna kan7sbo ch7al mn playlist 3ndo cliente
		int totalPlaylists =
				playlistDAO.contarPlaylistsCliente(idCliente);

		// hna ila cliente FREE w 3ndo 3 playlists
		if (tipoCliente.equals("FREE") &&
				totalPlaylists >= 3) {

			// kanrj3o null bach panel yban message
			return null;
		}

		// hna kansaybo object playlist
		Playlist playlist = new Playlist();

		playlist.setTitulo(titulo);

		playlist.setIdCleinte(idCliente);

		playlist.setFechaCreacion(
				java.time.LocalDate.now()
		);

		// hna kaninsertiw playlist
		int idPlaylist =
				playlistDAO.insertarPlaylistYDevolverId(playlist);

		// hna kan7to id li tsawb
		playlist.setIdPlaylist(idPlaylist);

		return playlist;
	}

	/**
	 * Metodo para anadir un audio a favoritos.
	 * El audio puede ser una cancion o un podcast.
	 * 
	 * @param idCliente id del cliente
	 * @param audio audio que se quiere anadir
	 */
	// hna kanzido audio l favoritos
	// audio y9der ikon cancion ola podcast
	public void anadirFavorito(int idCliente, Audio audio) {

		// kan3yto DAO bach ydkhl f tabla favoritos
		playlistDAO.insertFavorito(idCliente, audio);
	}

	/**
	 * Metodo para obtener todas las playlists del cliente.
	 * 
	 * @param idCliente id del cliente
	 * @return lista de playlists del cliente
	 */
	// hna kanرجعو ga3 playlists dyal cliente
	public ArrayList<Playlist> getMisPlaylist(int idCliente) {

		return playlistDAO.getPlaylistsPorCliente(idCliente);

	}

	/**
	 * Metodo para insertar una playlist nueva.
	 * 
	 * @param playlist playlist que se quiere insertar
	 */
	public void insertarPlaylistNueva(Playlist playlist) {

		playlistDAO.insertPlaylist(playlist);

	}

	/**
	 * Metodo para borrar una playlist por titulo.
	 * 
	 * @param idCliente id del cliente
	 * @param titulo titulo de la playlist
	 * @return true si se ha borrado correctamente
	 */
	public boolean borrarPlaylistPorTitulo(int idCliente, String titulo) {

		return playlistDAO.deletePlaylistPorTitulo(idCliente, titulo);

	}

	/**
	 * Metodo para obtener una playlist por titulo.
	 * 
	 * @param idCliente id del cliente
	 * @param titulo titulo de la playlist
	 * @return playlist encontrada
	 */
	public Playlist getPlaylistPorTitulo(int idCliente, String titulo) {

		// hna kan3yto l DAO bach yjib playlist b titulo
		return playlistDAO.getPlaylistPorTitulo(idCliente, titulo);
	}

	/**
	 * Metodo para obtener las canciones de una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @return lista con nombres de canciones
	 */
	public ArrayList<String> getCancionesDePlaylist(int idPlaylist) {

		// hna kan3yto l DAO bach yjib canciones dyal playlist
		return playlistDAO.getCancionesDePlaylist(idPlaylist);
	}

	/**
	 * Metodo para insertar una cancion en una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 */
	public void insertarCancionEnPlaylist(int idPlaylist, String idCancion) {

		playlistDAO.insertarCancionEnPlaylist(idPlaylist, idCancion);
	}

	/**
	 * Metodo para borrar las playlists de un cliente.
	 * 
	 * @param idCliente id del cliente
	 */
	// hna kanmse7o playlists 9bel importar
	public void borrarPlaylistsCliente(int idCliente) {

		playlistDAO.borrarPlaylistsCliente(idCliente);
	}

	/**
	 * Metodo para insertar una playlist y devolver su id.
	 * 
	 * @param playlist playlist que se quiere insertar
	 * @return id de la playlist creada
	 */
	// hna kaninsertiw playlist w kanrj3o id dyalha
	public int insertarPlaylistYDevolverId(Playlist playlist) {

		return playlistDAO.insertarPlaylistYDevolverId(playlist);
	}

	/**
	 * Metodo para obtener el id de un audio por su nombre.
	 * 
	 * @param nombreCancion nombre del audio
	 * @return id del audio encontrado
	 */
	// hna kanjibo id dyal audio b smiya
	public String getIdAudioPorNombre(String nombreCancion) {

		return playlistDAO.getIdAudioPorNombre(nombreCancion);
	}

	/**
	 * Metodo para borrar una cancion de una playlist.
	 * 
	 * @param idPlaylist id de la playlist
	 * @param idCancion id de la cancion
	 */
	// hna kanmse7o canción mn playlist
	public void borrarCancionDePlaylist(int idPlaylist, String idCancion) {

		playlistDAO.borrarCancionDePlaylist(idPlaylist, idCancion);
	}

	/**
	 * Metodo para obtener las canciones de una playlist como objetos.
	 * 
	 * @param idPlaylist id de la playlist
	 * @return lista de canciones
	 */
	// hna kanjibo canciones dyal playlist
	public ArrayList<Cancion> getCancionesObjetosDePlaylist(int idPlaylist) {

		return playlistDAO.getCancionesObjetosDePlaylist(idPlaylist);
	}
}
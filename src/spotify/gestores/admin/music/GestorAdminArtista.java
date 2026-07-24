package spotify.gestores.admin.music;

import spotify.modelo.dao.admin.music.AdminArtistaDAO;
import spotify.modelo.pojos.Musico;

public class GestorAdminArtista {

	private AdminArtistaDAO adminArtistaDAO;

	public GestorAdminArtista() {

		// hna kansaybo DAO dyal admin artistas
		adminArtistaDAO = new AdminArtistaDAO();
	}

	// hna kanzido artista jdida
	public void insertarArtista(Musico musico) {

		adminArtistaDAO.insertarArtista(musico);
	}

	// hna kanmodifiw artista
	public void modificarArtista(Musico musico) {

		adminArtistaDAO.modificarArtista(musico);
	}

	// hna kanmse7o artista
	public void eliminarArtista(String idArtista) {

		adminArtistaDAO.eliminarArtista(idArtista);
	}
}
package spotify.gestores.cliente.podcast;

import java.util.ArrayList;

import spotify.modelo.dao.cliente.podcast.PodcastDAO;
import spotify.modelo.dao.cliente.podcast.PodcasterDAO;
import spotify.modelo.pojos.Podcast;
import spotify.modelo.pojos.Podcaster;

public class GestorPodcast {

	// DAO dyal podcaster
	private PodcasterDAO podcasterDAO;

	// DAO dyal podcast
	private PodcastDAO podcastDAO;

	// =====================================================
	// PODCASTERS
	// =====================================================

	public ArrayList<Podcaster> getPodcasters() {

		// hna kansawbo object mn DAO
		podcasterDAO = new PodcasterDAO();

		// hna kan3yto l DAO bach tjib podcasters mn BBDD
		ArrayList<Podcaster> podcasters =
				podcasterDAO.getPodcasters();

		// hna kancheckiw wach kaynin results
		if (podcasters == null || podcasters.isEmpty()) {

			System.out.println("no hay podcasters!");

			return null;

		} else {

			// hna kanرجعو liste dyal podcasters
			return podcasters;
		}
	}

	// =====================================================
	// PODCASTS
	// =====================================================

public ArrayList<Podcast> getPodcastsByPodcaster(String idPodcaster) {

	// hna kansawbo object mn DAO
	podcastDAO = new PodcastDAO();

	// hna kan3yto l DAO bach tjib podcasts
	ArrayList<Podcast> podcasts =
			podcastDAO.getPodcastsByPodcaster(idPodcaster);

	// hna kancheckiw wach kaynin podcasts
	if (podcasts == null || podcasts.isEmpty()) {

		System.out.println("no hay podcasts!");

		return null;

	} else {

		// hna kanرجعو liste dyal podcasts
		return podcasts;
	}
}
}
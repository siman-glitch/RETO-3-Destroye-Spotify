package spotify.modelo.pojos;

import java.util.List;
import java.util.Objects;

public class Cancion extends Audio {
	
	private Album album;
	private List<Artista> artistasInvitados;
	private boolean reproduciendo;
	
	public Cancion() {
		this.reproduciendo = false;
	}

	public Cancion(String idAudio, String titulo, int duracion, String archivo, Album album, List<Artista> artistasInvitados) {
		super(idAudio, titulo, duracion, archivo);
		this.album = album;
		this.artistasInvitados = artistasInvitados;
		this.reproduciendo = false;
	}

	public boolean sonando() {
		if (!reproduciendo) {
			return true;
		} else {
			return false;
		}
	}

	public String getCancion() {
		return getArchivo();
	}

	public void setCancion(String cancion) {
		setArchivo(cancion);
	}

	public boolean isReproduciendo() {
		return reproduciendo;
	}

	public void setReproduciendo(boolean reproduciendo) {
		this.reproduciendo = reproduciendo;
	}

	public Album getAlbum() {
		return album;
	}

	public void setAlbum(Album album) {
		this.album = album;
	}

	public List<Artista> getArtistasInvitados() {
		return artistasInvitados;
	}

	public void setArtistasInvitados(List<Artista> artistasInvitados) {
		this.artistasInvitados = artistasInvitados;
	}

	@Override
	public String toString() {
		return "Cancion [album=" + album + ", artistasInvitados=" + artistasInvitados + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(album, artistasInvitados, reproduciendo);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cancion other = (Cancion) obj;
		return Objects.equals(album, other.album)
				&& Objects.equals(artistasInvitados, other.artistasInvitados)
				&& reproduciendo == other.reproduciendo;
	}
}
package spotify.modelo.pojos;

import java.util.Objects;

public class Album {

	private String idAlbum;
	private String titulo;
	private String genero;
	private int anioPublicacion;
	private String imagen;
	private String idMusico;

	public Album() {
		super();
	}

	public Album(String idAlbum, String titulo, String genero, int anioPublicacion, String imagen, String idMusico) {
		super();
		this.idAlbum = idAlbum;
		this.titulo = titulo;
		this.genero = genero;
		this.anioPublicacion = anioPublicacion;
		this.imagen = imagen;
		this.idMusico = idMusico;
	}

	public String getIdAlbum() {
		return idAlbum;
	}

	public void setIdAlbum(String idAlbum) {
		this.idAlbum = idAlbum;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getAnioPublicacion() {
		return anioPublicacion;
	}

	public void setAnioPublicacion(int anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getIdMusico() {
		return idMusico;
	}

	public void setIdMusico(String idMusico) {
		this.idMusico = idMusico;
	}

	@Override
	public String toString() {
		return "Album [idAlbum=" + idAlbum + ", titulo=" + titulo + ", genero=" + genero
				+ ", anioPublicacion=" + anioPublicacion + ", imagen=" + imagen
				+ ", idMusico=" + idMusico + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(idAlbum, titulo, genero, anioPublicacion, imagen, idMusico);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;

		Album other = (Album) obj;

		return anioPublicacion == other.anioPublicacion
				&& Objects.equals(idAlbum, other.idAlbum)
				&& Objects.equals(titulo, other.titulo)
				&& Objects.equals(genero, other.genero)
				&& Objects.equals(imagen, other.imagen)
				&& Objects.equals(idMusico, other.idMusico);
	}
}
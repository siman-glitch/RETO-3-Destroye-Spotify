package spotify.modelo.pojos;

import java.util.Objects;

public  abstract class Artista {

	
	public Artista() {
		
	}
	protected String idArtista;
	protected String nombreArtista;
	protected String imagen;
	public Artista(String idArtista, String nombreArtista, String imagen) {
		super();
		this.idArtista = idArtista;
		this.nombreArtista = nombreArtista;
		this.imagen = imagen;
	}

	public String getIdArtista() {
		return idArtista;
	}
	public void setIdArtista(String idArtista) {
		this.idArtista = idArtista;
	}
	public String getNombreArtista() {
		return nombreArtista;
	}
	public void setNombreArtista(String nombreArtista) {
		this.nombreArtista = nombreArtista;
	}
	public String getImagen() {
		return imagen;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	@Override
	public String toString() {
		return "Artista [idArtista=" + idArtista + ", nombreArtista=" + nombreArtista + ", imagen=" + imagen + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(idArtista, imagen, nombreArtista);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Artista other = (Artista) obj;
		return idArtista == other.idArtista && Objects.equals(imagen, other.imagen)
				&& Objects.equals(nombreArtista, other.nombreArtista);
	}

	
	
	
	
	
}

package spotify.modelo.pojos;

import java.util.Objects;

public class Podcaster extends Artista {


    private String descripcion;

	public Podcaster(int idArtista, String nombreArtista, String imagen, String descripcion) {
		super();
		this.descripcion = descripcion;
	}

	public Podcaster() {
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "Podcaster [descripcion=" + descripcion + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(descripcion);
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
		Podcaster other = (Podcaster) obj;
		return Objects.equals(descripcion, other.descripcion);
	}
	
}

package spotify.modelo.pojos;

import java.time.LocalDate;
import java.util.Objects;

public class Musico  extends Artista{
	
	
	    public Musico() {
	}
		private String descripcion;
	    private String genero;
	    private LocalDate fechaCreacion;
		public Musico(int idArtista, String nombreArtista, String imagen, String descripcion, String genero,
				LocalDate fechaCreacion) {
			super();
			this.descripcion = descripcion;
			this.genero = genero;
			this.fechaCreacion = fechaCreacion;
		}
		public Musico(int idArtista, String nombreArtista, String imagen) {
			super();
		}
		public String getDescripcion() {
			return descripcion;
		}
		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
		public String getGenero() {
			return genero;
		}
		public void setGenero(String genero) {
			this.genero = genero;
		}
		public LocalDate getFechaCreacion() {
			return fechaCreacion;
		}
		public void setFechaCreacion(LocalDate fechaCreacion) {
			this.fechaCreacion = fechaCreacion;
		}
		@Override
		public String toString() {
			return "Musico [descripcion=" + descripcion + ", genero=" + genero + ", fechaCreacion=" + fechaCreacion
					+ "]";
		}
		@Override
		public int hashCode() {
			final int prime = 31;
			int result = super.hashCode();
			result = prime * result + Objects.hash(descripcion, fechaCreacion, genero);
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
			Musico other = (Musico) obj;
			return Objects.equals(descripcion, other.descripcion) && Objects.equals(fechaCreacion, other.fechaCreacion)
					&& Objects.equals(genero, other.genero);
		}

	
}

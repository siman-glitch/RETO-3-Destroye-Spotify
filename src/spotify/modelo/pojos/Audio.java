package spotify.modelo.pojos;

import java.util.Objects;

public  abstract class Audio   {

	
	protected 	String idAudio;
	protected String titulo;
	protected int duracion;
	protected String Archivo;
	public Audio(String idAudio, String titulo, int duracion, String archivo) {
		super();
		this.idAudio = idAudio;
		this.titulo = titulo;
		this.duracion = duracion;
		Archivo = archivo;
	}
	public Audio() {
		super();
	}
	public String getIdAudio() {
		return idAudio;
	}
	public void setIdAudio(String idAudio) {
		this.idAudio = idAudio;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public int getDuracion() {
		return duracion;
	}
	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}
	public String getArchivo() {
		return Archivo;
	}
	public void setArchivo(String archivo) {
		Archivo = archivo;
	}
	@Override
	public String toString() {
		return "Audio [idAudio=" + idAudio + ", titulo=" + titulo + ", duracion=" + duracion + ", Archivo=" + Archivo
				+ "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(Archivo, duracion, idAudio, titulo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Audio other = (Audio) obj;
		return Objects.equals(Archivo, other.Archivo) && duracion == other.duracion && idAudio == other.idAudio
				&& Objects.equals(titulo, other.titulo);
	}

	
	
	
	
	
	
}

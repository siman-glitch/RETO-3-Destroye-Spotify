package spotify.modelo.pojos;

import java.util.Objects;

public class Podcast  extends Audio{

	private String colaboradores;
	private String idPodcaster;
	public String getColaboradores() {
		return colaboradores;
	}
	public void setColaboradores(String colaboradores) {
		this.colaboradores = colaboradores;
	}
	public String getIdPodcaster() {
		return idPodcaster;
	}
	public void setIdPodcaster(String idPodcaster) {
		this.idPodcaster = idPodcaster;
	}
	public Podcast(String idAudio, String titulo, int duracion, String archivo, String colaboradores,
			String idPodcaster) {
		super(idAudio, titulo, duracion, archivo);
		this.colaboradores = colaboradores;
		this.idPodcaster = idPodcaster;
	}
	public Podcast() {
	}
	@Override
	public String toString() {
		return "Podcast [colaboradores=" + colaboradores + ", idPodcaster=" + idPodcaster + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(colaboradores, idPodcaster);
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
		Podcast other = (Podcast) obj;
		return Objects.equals(colaboradores, other.colaboradores) && Objects.equals(idPodcaster, other.idPodcaster);
	}



	
	
	
}

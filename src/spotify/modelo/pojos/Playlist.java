package spotify.modelo.pojos;

import java.time.LocalDate;
import java.util.Objects;

public class Playlist {
	
	
	
	
    private int idPlaylist;
    private String titulo ;	  
    private LocalDate fechaCreacion ;
    private  int IdCleinte;
	public Playlist(int idPlaylist, String titulo, LocalDate fechaCreacion, int idCleinte) {
		super();
		this.idPlaylist = idPlaylist;
		this.titulo = titulo;
		this.fechaCreacion = fechaCreacion;
		IdCleinte = idCleinte;
	}
	public Playlist() {
		super();
	}
	public int getIdPlaylist() {
		return idPlaylist;
	}
	public void setIdPlaylist(int idPlaylist) {
		this.idPlaylist = idPlaylist;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDate fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public int getIdCleinte() {
		return IdCleinte;
	}
	public void setIdCleinte(int idCleinte) {
		IdCleinte = idCleinte;
	}
	@Override
	public String toString() {
		return "Playlist [idPlaylist=" + idPlaylist + ", titulo=" + titulo + ", fechaCreacion=" + fechaCreacion
				+ ", IdCleinte=" + IdCleinte + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(IdCleinte, fechaCreacion, idPlaylist, titulo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Playlist other = (Playlist) obj;
		return IdCleinte == other.IdCleinte && Objects.equals(fechaCreacion, other.fechaCreacion)
				&& idPlaylist == other.idPlaylist && Objects.equals(titulo, other.titulo);
	}
	
}

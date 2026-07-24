package spotify.modelo.pojos;

import java.util.Objects;

public class Administrador  extends Usuario {

	
    private int idAdmin;
    private String nombre;
	public int getIdAdmin() {
		return idAdmin;
	}
	public void setIdAdmin(int idAdmin) {
		this.idAdmin = idAdmin;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Administrador() {
		super();
	}
	public Administrador(int idAdmin, String nombre) {
		super();
		this.idAdmin = idAdmin;
		this.nombre = nombre;
	}
	@Override
	public String toString() {
		return "Administrador [idAdmin=" + idAdmin + ", nombre=" + nombre + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(idAdmin, nombre);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Administrador other = (Administrador) obj;
		return idAdmin == other.idAdmin && Objects.equals(nombre, other.nombre);
	}
	public Administrador(int idUsuario, String usuario, String contrasena) {
		super(idUsuario, usuario, contrasena);
	}

}

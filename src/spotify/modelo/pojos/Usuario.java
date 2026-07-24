package spotify.modelo.pojos;

import java.util.Objects;

public abstract class Usuario   {
	
	
	protected int idUsuario;
	protected String usuario;
	protected String contrasena;
	public int getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getContrasena() {
		return contrasena;
	}
	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}
	public Usuario(int idUsuario, String usuario, String contrasena) {
		super();
		this.idUsuario = idUsuario;
		this.usuario = usuario;
		this.contrasena = contrasena;
	}
	public Usuario() {
		super();
	}
	@Override
	public String toString() {
		return "Usuario [idUsuario=" + idUsuario + ", usuario=" + usuario + ", contrasena=" + contrasena + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(contrasena, idUsuario, usuario);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(contrasena, other.contrasena) && idUsuario == other.idUsuario
				&& Objects.equals(usuario, other.usuario);
	}
}
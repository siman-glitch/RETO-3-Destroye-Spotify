package spotify.gestores.admin.login;

import spotify.modelo.dao.admin.login.AdministradorDAO;

/**
 * Esta clase gestiona el login del administrador.
 * Verifica los datos del usuario para iniciar sesion.
 */
public class GestorAdmin {

	private AdministradorDAO administradorDAO;

	/**
	 * Constructor del gestor administrador.
	 * Inicializa el DAO del administrador.
	 */
	public GestorAdmin() {

		// hna kansaybo DAO dyal admin
		administradorDAO = new AdministradorDAO();
	}

	/**
	 * Metodo para comprobar el login del administrador.
	 * 
	 * @param usuario nombre del administrador
	 * @param contrasena contrasena del administrador
	 * @return true si el login es correcto
	 */
	// hna kanverifiw login dyal admin
	public boolean loginAdmin(String usuario, String contrasena) {

		return administradorDAO.loginAdmin(usuario, contrasena);
	}
}
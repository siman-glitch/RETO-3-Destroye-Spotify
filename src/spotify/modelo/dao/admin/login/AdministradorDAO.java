package spotify.modelo.dao.admin.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona el acceso del administrador a la base de datos.
 * Permite verificar el login del administrador.
 */
public class AdministradorDAO {

	/**
	 * Metodo para comprobar el login del administrador.
	 * 
	 * @param usuario nombre del administrador
	 * @param contrasena contrasena del administrador
	 * @return true si el login es correcto
	 */
	// hna kanverifiw login dyal admin
	public boolean loginAdmin(String usuario, String contrasena) {

		boolean correcto = false;

		Connection connection = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String sql = "SELECT * FROM administrador WHERE Usuario = ? AND Contrasena = ?";

		try {

			Class.forName(ConexionBD.DRIVER);

			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			ps = connection.prepareStatement(sql);

			ps.setString(1, usuario);
			ps.setString(2, contrasena);

			rs = ps.executeQuery();

			if (rs.next()) {
				correcto = true;
			}

		} catch (Exception e) {

			System.out.println("Error loginAdmin - " + e.getMessage());

		} finally {

			try {
				if (rs != null) rs.close();
			} catch (Exception e) {}

			try {
				if (ps != null) ps.close();
			} catch (Exception e) {}

			try {
				if (connection != null) connection.close();
			} catch (Exception e) {}
		}

		return correcto;
	}
}
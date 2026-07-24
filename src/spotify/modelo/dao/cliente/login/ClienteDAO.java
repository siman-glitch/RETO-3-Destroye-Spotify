package spotify.modelo.dao.cliente.login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import spotify.modelo.pojos.Cliente;
import spotify.modelo.utils.ConexionBD;

/**
 * Esta clase gestiona los clientes en la base de datos.
 * Permite hacer login y registrar clientes.
 */
public class ClienteDAO {

	/**
	 * Metodo para comprobar el login del cliente.
	 * 
	 * @param usuario nombre de usuario del cliente
	 * @param contrasena contrasena del cliente
	 * @return cliente encontrado o null si no existe
	 */
	public Cliente logincliente(String usuario, String contrasena) {

		// hna object cliente ghadi n3emroha ila login shih
		Cliente c = null;

		// hna query dyal login
		String sql = "SELECT * FROM cliente WHERE Usuario = ? AND Contrasena = ?";

		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;

		try {
			// hna kanloadiw driver dyal mysql
			Class.forName(ConexionBD.DRIVER);

			// hna kan7ello connection m3a database
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS
			);

			// hna kanwajdo query
			preparedStatement = connection.prepareStatement(sql);

			// hna kan3tiw usuario l ? lola
			preparedStatement.setString(1, usuario);

			// hna kan3tiw contrasena l ? tania
			preparedStatement.setString(2, contrasena);

			// hna kanexecutiw query
			resultSet = preparedStatement.executeQuery();

			// hna ila l9ina client
			if (resultSet.next()) {

				// hna kansawbo cliente
				c = new Cliente();

				// hna kan3emro cliente mn database
				c.setIdUsuario(resultSet.getInt("IdCliente"));
				c.setNombre(resultSet.getString("Nombre"));
				c.setApellido(resultSet.getString("Apellidos"));
				c.setUsuario(resultSet.getString("Usuario"));
				c.setContrasena(resultSet.getString("Contrasena"));

				// hna kan7awlo sql date l localdate
				c.setFechaNacimiento(
						resultSet.getDate("FechaNacimiento").toLocalDate()
				);

				c.setFechaRegistro(
						resultSet.getDate("FechaRegistro").toLocalDate()
				);

				// hna kancheckiw wach premium
				c.setEsPremium(
						resultSet.getString("Tipo").equalsIgnoreCase("PREMIUM")
				);

				// hna kanرجعو cliente
				return c;
			}

		} catch (SQLException sqle) {
			System.out.println("Error con la BBDD - " + sqle.getMessage());

		} catch (Exception e) {
			System.out.println("Error generico - " + e.getMessage());

		} finally {

			// hna kanseddo resultSet
			try {
				if (resultSet != null)
					resultSet.close();
			} catch (Exception e) {}

			// hna kanseddo preparedStatement
			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			// hna kanseddo connection
			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}

		// hna ila mal9inach client
		return c;
	}

	/**
	 * Metodo para insertar un cliente nuevo.
	 * 
	 * @param cliente cliente que se quiere registrar
	 */
	public void insertCliente(Cliente cliente) {

		// connexion database
		Connection connection = null;

		// prepared statement
		PreparedStatement preparedStatement = null;

		// query insert
		String sql = "INSERT INTO cliente "
				+ "(Nombre, Apellidos, Usuario, Contrasena, FechaNacimiento, FechaRegistro, Tipo, IdIdioma) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try {

			// load driver mysql
			Class.forName(ConexionBD.DRIVER);

			// open connexion
			connection = DriverManager.getConnection(
					ConexionBD.URL,
					ConexionBD.USER,
					ConexionBD.PASS);

			// prepare query
			preparedStatement = connection.prepareStatement(sql);
			// nombre
			preparedStatement.setString(1, cliente.getNombre());
			// apellido
			preparedStatement.setString(2, cliente.getApellido());
			// usuario
			preparedStatement.setString(3, cliente.getUsuario());
			// contraseña
			preparedStatement.setString(4, cliente.getContrasena());
			// fecha nacimiento
			preparedStatement.setDate(5,java.sql.Date.valueOf(cliente.getFechaNacimiento()));
			// fecha registro
			preparedStatement.setDate(6,java.sql.Date.valueOf(cliente.getFechaRegistro()));
			// tipo cliente
			preparedStatement.setString(7,cliente.isEsPremium() ? "PREMIUM" : "FREE");
			// idioma
			preparedStatement.setString(8, cliente.getIdioma());
			// execute insert
			
			
			preparedStatement.executeUpdate();
			System.out.println("Cliente insertado correctamente");
		} catch (SQLException sqle) {

			System.out.println(
					"Error BBDD: "
					+ sqle.getMessage());

		} catch (Exception e) {

			System.out.println(
					"Error general: "
					+ e.getMessage());

		} finally {

			// close statement
			try {
				if (preparedStatement != null)
					preparedStatement.close();
			} catch (Exception e) {}

			// close connexion
			try {
				if (connection != null)
					connection.close();
			} catch (Exception e) {}
		}
	}}
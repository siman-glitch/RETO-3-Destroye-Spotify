package spotify.gestores.cliente.logincliente;

import spotify.modelo.dao.cliente.login.ClienteDAO;
import spotify.modelo.pojos.Cliente;

/**
 * Esta clase gestiona los clientes.
 * Permite iniciar sesion y registrar clientes nuevos.
 */
public class GestorClientes {

	
	private ClienteDAO clientedao;
	
	
	/**
	 * Constructor del gestor de clientes.
	 * Inicializa el DAO de clientes.
	 */
	public GestorClientes() {
		this.clientedao = new ClienteDAO();
	}
	
	
	
	/**
	 * Metodo para verificar el login del cliente.
	 * 
	 * @param usuario nombre del usuario
	 * @param contrasena contrasena del usuario
	 * @return cliente si el login es correcto
	 */
	public Cliente loginCliente(String usuario , String contrasena) {		
		if(usuario == null || usuario.isBlank()  || contrasena==null ||contrasena.isBlank()) {
			return null;
		}else {
			// hna kansifto usuario/password l DAO
	        // DAO ghadi y9leb f BD
			Cliente cliente=clientedao.logincliente(usuario, contrasena);

			
			
		    // ila cliente == null => login ghalat
	        // ila cliente != null => login shih
		return cliente;
		
		
		}}	
		
		/**
		 * Metodo para registrar un cliente nuevo.
		 * 
		 * @param cliente cliente que se quiere registrar
		 */
		public void registrarCliente(Cliente cliente ) {
		    // hna kancreatew DAO
		    ClienteDAO clienteDAO = new ClienteDAO();
			
		    clienteDAO.insertCliente(cliente);
		    
		    
		}


}
package spotify.vistas.paneles.cliente.login;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import spotify.gestores.admin.login.GestorAdmin;
import spotify.gestores.cliente.logincliente.GestorClientes;
import spotify.modelo.pojos.Cliente;
import spotify.vistas.paneles.admin.login.PanelAdmin;
import spotify.vistas.paneles.cliente.menu.PanelMenu;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelLogin extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;
	private JTextField usuarioText;
	private JButton btnLogin;
	private JButton btnRegistrar;
	private JComboBox ClienteOrAdm;
	private JPasswordField contrasenaTexto;

	public PanelLogin(VentanaPrincipal ventanaprincipal) {
		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style dyal panel
		Estilo.aplicarFondo(this);
		setLayout(null);

		// header w footer
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		JPanel footer = Estilo.crearFooter();
		add(footer);

		// label w field dyal usuario
		JLabel usuario = new JLabel("Usuario");
		Estilo.estiloLabel(usuario);
		usuario.setBounds(115, 120, 100, 25);
		add(usuario);

		usuarioText = new JTextField();
		Estilo.estiloCampo(usuarioText);
		usuarioText.setBounds(260, 115, 170, 32);
		add(usuarioText);
		usuarioText.setColumns(10);

		// label w field dyal contraseña
		JLabel contrasnea = new JLabel("Contraseña");
		Estilo.estiloLabel(contrasnea);
		contrasnea.setBounds(115, 180, 120, 25);
		add(contrasnea);

		contrasenaTexto = new JPasswordField();
		Estilo.estiloCampo(contrasenaTexto);
		contrasenaTexto.setBounds(260, 175, 170, 32);
		add(contrasenaTexto);

		// combo bach nkhtaro cliente ola admin
		ClienteOrAdm = new JComboBox();
		ClienteOrAdm.setModel(new DefaultComboBoxModel(new String[] { "Cliente", "Admin" }));
		Estilo.estiloCombo(ClienteOrAdm);
		ClienteOrAdm.setBounds(260, 245, 170, 32);
		add(ClienteOrAdm);

		// boton login
		btnLogin = new JButton("Iniciar sesión");
		Estilo.estiloBoton(btnLogin);
		btnLogin.setBounds(85, 335, 170, 45);

		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String usuario = usuarioText.getText().trim();
				String contrasena = new String(contrasenaTexto.getPassword()).trim();

				// ila chi campo khawi
				if (usuario.isEmpty() || contrasena.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Rellena los campos");
					return;
				}

				String tipoUsuario = ClienteOrAdm.getSelectedItem().toString();

				if (tipoUsuario.equals("Cliente")) {

					// login dyal cliente
					GestorClientes gestorcliente = new GestorClientes();
					Cliente cliente = gestorcliente.loginCliente(usuario, contrasena);

					if (cliente != null) {
						JOptionPane.showMessageDialog(null, "Login correcto");
						ventanaprincipal.cambiarPanel(new PanelMenu(ventanaprincipal, cliente));
					} else {
						JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
					}

				} else if (tipoUsuario.equals("Admin")) {

					// login dyal admin
					GestorAdmin gestorAdmin = new GestorAdmin();
					boolean loginCorrecto = gestorAdmin.loginAdmin(usuario, contrasena);

					if (loginCorrecto) {
						JOptionPane.showMessageDialog(null, "Login admin correcto");
						ventanaprincipal.cambiarPanel(new PanelAdmin(ventanaprincipal));
					} else {
						JOptionPane.showMessageDialog(null, "Admin incorrecto");
					}
				}
			}
		});

		add(btnLogin);

		// boton registro
		btnRegistrar = new JButton("Registrarse");
		Estilo.estiloBoton(btnRegistrar);
		btnRegistrar.setBounds(290, 335, 170, 45);

		btnRegistrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelRegistro(ventanaprincipal));
			}
		});

		add(btnRegistrar);
	}
}
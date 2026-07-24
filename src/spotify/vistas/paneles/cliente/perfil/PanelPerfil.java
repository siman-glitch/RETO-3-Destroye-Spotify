package spotify.vistas.paneles.cliente.perfil;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import spotify.modelo.pojos.Cliente;
import spotify.vistas.paneles.cliente.menu.PanelMenu;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelPerfil extends JPanel {

	private static final long serialVersionUID = 1L;

	// hna kanstokiw referencia dyal ventana principale
	private VentanaPrincipal ventanaPrincipal;

	// hna kanstokiw cliente li dar login
	private Cliente clienteActual;

	public PanelPerfil(VentanaPrincipal ventanaPrincipal, Cliente clienteActual) {

		// hna kan7fedo ventana principale
		this.ventanaPrincipal = ventanaPrincipal;

		// hna kan7fedo cliente li dkhal
		this.clienteActual = clienteActual;

		// hna kan3tiw l panel background noir
		Estilo.aplicarFondo(this);

		// layout libre bach n7rko components kif ma bghina
		setLayout(null);

		// =====================================================
		// HEADER
		// =====================================================

		// hna kansaybo header dyal spotify
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		// =====================================================
		// FOOTER
		// =====================================================

		// footer lt7t dyal app
		JPanel footer = Estilo.crearFooter();
		add(footer);

		// =====================================================
		// BUTTON ATRAS
		// =====================================================

		// bouton bach nrj3o l menu
		JButton Button_Atras = new JButton("Atrás");

		// hna kan3tiwh style
		Estilo.estiloBoton(Button_Atras);

		Button_Atras.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// mlli user yclicki atras nrj3oh l menu
				// w kansifto m3ah nafs cliente li kan dakhil
				ventanaPrincipal.cambiarPanel(new PanelMenu(ventanaPrincipal, clienteActual));
			}
		});

		Button_Atras.setBounds(10, 71, 100, 35);
		add(Button_Atras);

		// =====================================================
		// TITRE
		// =====================================================

		// titre dyal page
		JLabel titulo = new JLabel("Perfil del usuario");

		// style dyal titre
		Estilo.estiloTitulo(titulo);
		titulo.setBounds(162, 87, 300, 30);
		add(titulo);

		// =====================================================
		// NOMBRE
		// =====================================================

		// label fixe
		JLabel lblNombre = new JLabel("Nombre:");

		Estilo.estiloLabel(lblNombre);

		lblNombre.setBounds(95, 145, 160, 20);

		add(lblNombre);

		// hna kanjibo smiya dyal cliente li dakhil
		JLabel valorNombre = new JLabel(clienteActual.getNombre());

		Estilo.estiloLabel(valorNombre);

		valorNombre.setBounds(300, 145, 180, 20);

		add(valorNombre);

		// =====================================================
		// APELLIDOS
		// =====================================================

		JLabel lblApellido = new JLabel("Apellidos:");

		Estilo.estiloLabel(lblApellido);

		lblApellido.setBounds(95, 175, 160, 20);

		add(lblApellido);

		// hna kanjibo apellido mn cliente
		JLabel valorApellido = new JLabel(clienteActual.getApellido());

		Estilo.estiloLabel(valorApellido);

		valorApellido.setBounds(300, 175, 180, 20);

		add(valorApellido);

		// =====================================================
		// USUARIO
		// =====================================================

		JLabel lblUsuario = new JLabel("Usuario:");

		Estilo.estiloLabel(lblUsuario);

		lblUsuario.setBounds(95, 205, 160, 20);

		add(lblUsuario);

		// hna kanjibo username dyal user
		JLabel valorUsuario = new JLabel(clienteActual.getUsuario());

		Estilo.estiloLabel(valorUsuario);

		valorUsuario.setBounds(300, 205, 180, 20);

		add(valorUsuario);

		// =====================================================
		// FECHA NACIMIENTO
		// =====================================================

		JLabel lblFechaNacimiento = new JLabel("Fecha nacimiento:");

		Estilo.estiloLabel(lblFechaNacimiento);

		lblFechaNacimiento.setBounds(95, 235, 170, 20);

		add(lblFechaNacimiento);

		// kan7awlo LocalDate l text b toString()
		JLabel valorFechaNacimiento = new JLabel(
				clienteActual.getFechaNacimiento().toString());

		Estilo.estiloLabel(valorFechaNacimiento);

		valorFechaNacimiento.setBounds(300, 235, 180, 20);

		add(valorFechaNacimiento);

		// =====================================================
		// EDAD
		// =====================================================

		JLabel lblEdad = new JLabel("Edad:");

		Estilo.estiloLabel(lblEdad);

		lblEdad.setBounds(95, 265, 160, 20);

		add(lblEdad);

		// getEdad katrj3 int
		// khasna n7awloha l String bach JLabel y9dr y9rah
		JLabel valorEdad = new JLabel(
				String.valueOf(clienteActual.getEdad()));

		Estilo.estiloLabel(valorEdad);

		valorEdad.setBounds(300, 265, 180, 20);

		add(valorEdad);

		// =====================================================
		// FECHA REGISTRO
		// =====================================================

		JLabel lblFechaRegistro = new JLabel("Fecha registro:");

		Estilo.estiloLabel(lblFechaRegistro);

		lblFechaRegistro.setBounds(95, 295, 160, 20);

		add(lblFechaRegistro);

		JLabel valorFechaRegistro = new JLabel(
				clienteActual.getFechaRegistro().toString());

		Estilo.estiloLabel(valorFechaRegistro);

		valorFechaRegistro.setBounds(300, 295, 180, 20);

		add(valorFechaRegistro);

		// =====================================================
		// PREMIUM
		// =====================================================

		// variable bach n7to fiha si/no
		String premiumTexto;

		// ila user premium
		if (clienteActual.isEsPremium()) {

			premiumTexto = "Sí";

		} else {

			// ila user machi premium
			premiumTexto = "No";
		}

		JLabel lblPremium = new JLabel("Premium:");

		Estilo.estiloLabel(lblPremium);

		lblPremium.setBounds(95, 326, 160, 20);

		add(lblPremium);

		// hna kanwriw wach premium ola la
		JLabel valorPremium = new JLabel(premiumTexto);

		Estilo.estiloLabel(valorPremium);

		valorPremium.setBounds(300, 326, 180, 20);

		add(valorPremium);

		// =====================================================
		// FECHA CADUCIDAD PREMIUM
		// =====================================================

		// variable bach n7to fiha date premium
		String fechaPremiumTexto;

		// ila user premium
		if (clienteActual.getFechaFinPremium() != null) {

			// kanjibo date premium
			fechaPremiumTexto =
					clienteActual.getFechaFinPremium().toString();

		} else {

			// ila ma3ndoch premium
			fechaPremiumTexto = "No tiene premium";
		}
	}
}
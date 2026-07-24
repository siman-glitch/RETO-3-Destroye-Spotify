package spotify.vistas.paneles.cliente.podcast;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;

import spotify.gestores.cliente.podcast.GestorPodcast;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Podcaster;
import spotify.vistas.paneles.cliente.menu.PanelMenu;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class PanelPodcasters extends JPanel {

	private static final long serialVersionUID = 1L;

	// variables dyal panel
	private VentanaPrincipal ventanaPrincipal;
	private Cliente clienteActual;

	public PanelPodcasters(VentanaPrincipal ventanaPrincipal, Cliente clienteActual) {

		// kanstokiw ventana w cliente
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;

		// background
		Estilo.aplicarFondo(this);

		// positions manual
		setLayout(null);

		// header
		JPanel header = Estilo.crearHeader("Spotify Podcast");
		add(header);

		// button atras
		JButton btn_atras = new JButton("Atrás");
		Estilo.estiloBoton(btn_atras);
		btn_atras.setBounds(45, 75, 140, 38);

		// ila clicka يرجع menu
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaPrincipal.cambiarPanel(new PanelMenu(ventanaPrincipal, clienteActual));
			}
		});

		add(btn_atras);

		// button perfil
		JButton perfil_usuario = new JButton("Perfil");
		Estilo.estiloBoton(perfil_usuario);
		perfil_usuario.setBounds(315, 75, 140, 38);

		// ila clicka يمشي perfil
		perfil_usuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));
			}
		});

		add(perfil_usuario);

		// title
		JLabel podcasters_title = new JLabel("Podcasters");
		Estilo.estiloTitulo(podcasters_title);
		podcasters_title.setBounds(160, 145, 220, 40);
		add(podcasters_title);

		// gestor bach njibo podcasters mn DB
		GestorPodcast gestorPodcast = new GestorPodcast();

		// list dyal podcasters
		ArrayList<Podcaster> podcasters = gestorPodcast.getPodcasters();

		// y dyal awal button
		int y = 210;

		// ila kaynin podcasters
		if (podcasters != null) {

			// ndoro 3la kol podcaster
			for (Podcaster podcaster : podcasters) {

				// button b smit podcaster
				JButton btnPodcaster = new JButton(podcaster.getNombreArtista());
				Estilo.estiloBoton(btnPodcaster);
				btnPodcaster.setBounds(140, y, 220, 42);

				// ila clicka يمشي panel podcasts
				btnPodcaster.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						ventanaPrincipal.cambiarPanel(new PanelPodcasts(ventanaPrincipal, clienteActual, podcaster));
					}
				});

				add(btnPodcaster);

				// nhbto button li morah
				y += 55;
			}
		}

		// footer
		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}
}
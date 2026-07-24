package spotify.vistas.paneles.cliente.podcast;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;

import spotify.gestores.cliente.podcast.GestorPodcast;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Podcast;
import spotify.modelo.pojos.Podcaster;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class PanelPodcasts extends JPanel {

	private static final long serialVersionUID = 1L;

	// ventana principale
	private VentanaPrincipal ventanaPrincipal;

	// client actuel
	private Cliente clienteActual;

	// podcaster actuel
	private Podcaster podcaster;

	public PanelPodcasts(VentanaPrincipal ventanaPrincipal, Cliente clienteActual, Podcaster podcaster) {

		// hna kanstokaw objects
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;
		this.podcaster = podcaster;

		// background spotify
		Estilo.aplicarFondo(this);

		// layout manual
		setLayout(null);

		// header dyal app
		JPanel header = Estilo.crearHeader("Spotify Podcast");
		add(header);

		// button atras
		JButton btn_atras = new JButton("Atrás");
		Estilo.estiloBoton(btn_atras);
		btn_atras.setBounds(45, 75, 140, 38);

		// ila user clicka nrj3o l panel podcasters
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaPrincipal.cambiarPanel(new PanelPodcasters(ventanaPrincipal, clienteActual));
			}
		});

		add(btn_atras);

		// button profil
		JButton perfil_usuario = new JButton("Perfil");
		Estilo.estiloBoton(perfil_usuario);
		perfil_usuario.setBounds(315, 75, 140, 38);

		// ila user clicka ymchi l profil
		perfil_usuario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));
			}
		});

		add(perfil_usuario);

		// titre principal
		JLabel podcasts_title = new JLabel("Podcasts");
		Estilo.estiloTitulo(podcasts_title);
		podcasts_title.setBounds(170, 135, 220, 40);
		add(podcasts_title);

		// smit podcaster actuel
		JLabel podcasterNombre = new JLabel("Podcaster: " + podcaster.getNombreArtista());
		Estilo.estiloTitulo(podcasterNombre);
		podcasterNombre.setBounds(110, 170, 320, 40);
		add(podcasterNombre);

		// gestor podcast
		GestorPodcast gestorPodcast = new GestorPodcast();

		// hna kanjibo podcasts dyal had podcaster
		ArrayList<Podcast> podcasts = gestorPodcast.getPodcastsByPodcaster(podcaster.getIdArtista());

		// y dyal awal button
		int y = 235;

		// ila kaynin podcasts
		if (podcasts != null) {

			// ndoro 3la kol podcast
			for (Podcast podcast : podcasts) {

				// button dyal podcast b smit podcast
				JButton btnPodcast = new JButton(podcast.getTitulo());
				Estilo.estiloBoton(btnPodcast);
				btnPodcast.setBounds(110, y, 260, 42);

				// ila user clicka 3la podcast n7llo reproduction podcast
				btnPodcast.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						ventanaPrincipal.cambiarPanel(new PanelReproduccionPodcast(ventanaPrincipal, clienteActual, podcaster, podcast));
					}
				});

				add(btnPodcast);

				// nhbto button li jay mn b3do
				y += 55;
			}
		}

		// footer spotify
		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}
}
package spotify.vistas.paneles.cliente.podcast;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.Timer;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.gestores.reproduccion.ControladorSonido;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Podcast;
import spotify.modelo.pojos.Podcaster;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class PanelReproduccionPodcast extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaPrincipal;
	private Cliente clienteActual;
	private Podcaster podcaster;
	private Podcast podcast;

	// hna controlador dyal sonido
	private ControladorSonido controladorSonido;

	public PanelReproduccionPodcast(VentanaPrincipal ventanaPrincipal, Cliente clienteActual, Podcaster podcaster,
			Podcast podcast) {

		// kanstokiw data li jat mn PanelPodcasts
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;
		this.podcaster = podcaster;
		this.podcast = podcast;

		// hna kan7awlo podcast l cancion bach ControladorSonido ykhdem
		ArrayList<Cancion> canciones = new ArrayList<Cancion>();

		Cancion cancionPodcast = new Cancion();

		// hna kan7to ruta dyal audio dyal podcast
		cancionPodcast.setCancion(podcast.getArchivo());

		// hna kan7to titulo
		cancionPodcast.setTitulo(podcast.getTitulo());

		// hna kanzidoha l lista
		canciones.add(cancionPodcast);

		// hna kansaybo controlador sonido
		controladorSonido = new ControladorSonido(canciones, 0);

		// fondo noir
		Estilo.aplicarFondo(this);

		// positions manual
		setLayout(null);

		// header
		JPanel header = Estilo.crearHeader("Spotify Podcast");
		add(header);

		// button atras
		JButton btn_atras = new JButton("Atrás");
		Estilo.estiloBoton(btn_atras);
		btn_atras.setBounds(20, 80, 120, 40);

		// ila clicka يرجع l PanelPodcasts
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido 9bel manbdel panel
				controladorSonido.pausar();

				ventanaPrincipal.cambiarPanel(new PanelPodcasts(ventanaPrincipal, clienteActual, podcaster));
			}
		});

		add(btn_atras);

		// button perfil
		JButton btnPerfil = new JButton("Perfil");
		Estilo.estiloBoton(btnPerfil);
		btnPerfil.setBounds(360, 80, 120, 40);

		// ila clicka يمشي profile
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido 9bel manmchiw profile
				controladorSonido.pausar();

				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));
			}
		});

		add(btnPerfil);

		// image dyal podcaster
		try {

			ImageIcon icon = new ImageIcon(podcaster.getImagen());

			if (icon.getIconWidth() != -1) {

				Image img = icon.getImage();

				Image imgScale = img.getScaledInstance(170, 170, Image.SCALE_SMOOTH);

				JLabel lblImagen = new JLabel(new ImageIcon(imgScale));

				lblImagen.setBounds(165, 130, 170, 170);

				add(lblImagen);
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, "Error imagen podcaster");
		}

		// titulo podcast
		JLabel lblTitulo = new JLabel("Podcast: " + podcast.getTitulo());
		lblTitulo.setBounds(70, 315, 380, 25);
		lblTitulo.setForeground(Color.WHITE);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 15));
		add(lblTitulo);

		// nombre podcaster
		JLabel lblPodcaster = new JLabel("Podcaster: " + podcaster.getNombreArtista());
		lblPodcaster.setBounds(70, 340, 380, 25);
		lblPodcaster.setForeground(Color.WHITE);
		add(lblPodcaster);

		// colaboradores
		JLabel lblColaboradores = new JLabel("Colaboradores: " + podcast.getColaboradores());
		lblColaboradores.setBounds(70, 365, 380, 25);
		lblColaboradores.setForeground(Color.WHITE);
		add(lblColaboradores);

		// contador
		JLabel lblTiempo = new JLabel("Duración: 0:00 / " + podcast.getDuracion());
		lblTiempo.setBounds(70, 390, 380, 25);
		lblTiempo.setForeground(Color.WHITE);
		add(lblTiempo);

		// segundos li dazo
		final int[] segundos = { 0 };

		// timer simulation
		Timer timer = new Timer(1000, new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				segundos[0]++;

				int minutos = segundos[0] / 60;

				int segundosRestantes = segundos[0] % 60;

				lblTiempo.setText("Duración: " + minutos + ":" + String.format("%02d", segundosRestantes) + " / "
						+ podcast.getDuracion());
			}
		});

		// button favorito
		JButton btnFavorito = new JButton("Favorito");
		Estilo.estiloBoton(btnFavorito);
		btnFavorito.setBounds(70, 430, 100, 25);

		// ila clicka nzido podcast favoritos
		btnFavorito.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				GestorPlaylist gestorPlaylist = new GestorPlaylist();

				gestorPlaylist.anadirFavorito(clienteActual.getIdUsuario(), podcast);

				JOptionPane.showMessageDialog(null, "Podcast añadido a favoritos correctamente!");
			}
		});

		add(btnFavorito);

		// button play
		JButton btnPlay = new JButton("Play");
		Estilo.estiloBoton(btnPlay);
		btnPlay.setBounds(200, 430, 90, 25);

		// play pause
		btnPlay.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (btnPlay.getText().equals("Play")) {

					btnPlay.setText("Pause");

					// hna kanbdaw sonido
					controladorSonido.reproducir();

					// hna kanbdaw compteur
					timer.start();

				} else {

					btnPlay.setText("Play");

					// hna kan7bso sonido
					controladorSonido.pausar();

					// hna kan7bso compteur
					timer.stop();
				}
			}
		});

		add(btnPlay);

		// button velocidad
		JButton btnVelocidad = new JButton("1x");
		Estilo.estiloBoton(btnVelocidad);
		btnVelocidad.setBounds(320, 430, 80, 25);

		// cambia velocidad visual
		btnVelocidad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (btnVelocidad.getText().equals("1x")) {

					btnVelocidad.setText("1.5x");

				} else if (btnVelocidad.getText().equals("1.5x")) {

					btnVelocidad.setText("0.5x");

				} else {

					btnVelocidad.setText("1x");
				}
			}
		});

		add(btnVelocidad);
	}
}
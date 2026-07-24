package spotify.vistas.paneles.cliente.musica;

import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.gestores.ficheros.GestorFicheros;
import spotify.gestores.reproduccion.ControladorSonido;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Musico;
import spotify.modelo.pojos.Playlist;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PanelReproduccionMusica extends JPanel {

	private VentanaPrincipal ventanaPrincipal;
	private Cliente clienteActual;
	private Musico musico;
	private Album album;
	private Cancion cancion;

	// hna kanstokaw canciones kamlin dyal album
	private ArrayList<Cancion> canciones;

	// hna kanstokaw indice dyal cancion actuelle
	private int indiceCancion;

	// hna controlador dyal sonido
	private ControladorSonido controladorSonido;

	private static final long serialVersionUID = 1L;

	public PanelReproduccionMusica(VentanaPrincipal ventanaPrincipal, Cliente clienteActual, Musico musico, Album album,
			ArrayList<Cancion> canciones, int indiceCancion) {

		// hna kanstokaw objets
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;
		this.musico = musico;
		this.album = album;
		this.canciones = canciones;
		this.indiceCancion = indiceCancion;

		// hna kanjibo cancion actuelle
		this.cancion = canciones.get(indiceCancion);

		// hna kansaybo controlador sonido
		controladorSonido = new ControladorSonido(canciones, indiceCancion);

		// layout libre
		setLayout(null);

		// fondo noir
		Estilo.aplicarFondo(this);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Spotify Music");

		header.setBounds(0, 0, 505, 65);

		add(header);

		// =========================
		// BUTTON ATRAS
		// =========================

		JButton btn_Atras = new JButton("Atrás");

		btn_Atras.setBounds(20, 80, 120, 40);

		Estilo.estiloBoton(btn_Atras);

		btn_Atras.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido
				controladorSonido.pausar();

				// hna kanrj3o l panel album
				ventanaPrincipal.cambiarPanel(new PanelAlbum(ventanaPrincipal, clienteActual, musico, album));
			}
		});

		add(btn_Atras);

		// =========================
		// BUTTON PERFIL
		// =========================

		JButton btnPerfil = new JButton("Perfil");

		btnPerfil.setBounds(360, 80, 120, 40);

		Estilo.estiloBoton(btnPerfil);

		btnPerfil.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido
				controladorSonido.pausar();

				// hna kan7llo panel profile
				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));
			}
		});

		add(btnPerfil);

		// =========================
		// IMAGE ALBUM
		// =========================

		try {

			ImageIcon icon = new ImageIcon(album.getImagen());

			if (icon.getIconWidth() != -1) {

				Image img = icon.getImage();

				Image imgScale = img.getScaledInstance(165, 165, Image.SCALE_SMOOTH);

				JLabel lblImagen = new JLabel(new ImageIcon(imgScale));

				lblImagen.setBounds(170, 135, 165, 165);

				add(lblImagen);

			} else {

				JOptionPane.showMessageDialog(null, "Imagen no encontrada");
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, "Error al cargar imagen");
		}

		// =========================
		// PANEL INFO
		// =========================

		JPanel panel = new JPanel();

		panel.setBounds(55, 365, 380, 105);

		panel.setLayout(null);

		panel.setBackground(Color.BLACK);

		panel.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));

		add(panel);

		JLabel lblInformacion = new JLabel("♪ Información");

		lblInformacion.setBounds(15, 5, 200, 20);

		lblInformacion.setForeground(Color.GREEN);

		lblInformacion.setFont(new Font("Arial", Font.BOLD, 17));

		panel.add(lblInformacion);

		JLabel lblTitulo = new JLabel("Título: " + cancion.getTitulo());

		lblTitulo.setBounds(20, 28, 330, 16);

		lblTitulo.setForeground(Color.WHITE);

		lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));

		panel.add(lblTitulo);

		JLabel lblArtista = new JLabel("Artista: " + musico.getNombreArtista());

		lblArtista.setBounds(20, 46, 330, 16);

		lblArtista.setForeground(Color.WHITE);

		lblArtista.setFont(new Font("Arial", Font.BOLD, 13));

		panel.add(lblArtista);

		JLabel lblAlbum = new JLabel("Álbum: " + album.getTitulo());

		lblAlbum.setBounds(20, 64, 330, 16);

		lblAlbum.setForeground(Color.WHITE);

		lblAlbum.setFont(new Font("Arial", Font.BOLD, 13));

		panel.add(lblAlbum);

		JLabel lblTiempo = new JLabel("Duración: 0:00 / " + cancion.getDuracion());

		lblTiempo.setBounds(20, 80, 330, 16);

		lblTiempo.setForeground(Color.WHITE);

		lblTiempo.setFont(new Font("Arial", Font.BOLD, 13));

		panel.add(lblTiempo);

		// =========================
		// TIMER
		// =========================

		final int[] segundos = { 0 };

		Timer timer = new Timer(1000, new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				segundos[0]++;

				int minutos = segundos[0] / 60;

				int segundosRestantes = segundos[0] % 60;

				lblTiempo.setText("Duración: " + minutos + ":" + String.format("%02d", segundosRestantes) + " / "
						+ cancion.getDuracion());
			}
		});

		// =========================
		// BUTTON PLAYLIST
		// =========================

		JButton btnPlaylist = new JButton("Playlist");

		btnPlaylist.setBounds(20, 355, 120, 25);

		Estilo.estiloBoton(btnPlaylist);

		btnPlaylist.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				GestorPlaylist gestorPlaylist = new GestorPlaylist();

				String titulo = JOptionPane.showInputDialog(null, "Nombre de la playlist:");

				if (titulo == null || titulo.trim().isEmpty()) {

					return;
				}

				// hna kancreiw playlist
				Playlist playlist = gestorPlaylist.crearPlaylistYDevolver(clienteActual.getIdUsuario(),
						clienteActual.isEsPremium() ? "PREMIUM" : "FREE", titulo.trim());

				// hna ila FREE وصل limite
				if (playlist == null) {

					JOptionPane.showMessageDialog(null, "Usuario FREE no puede tener mas de 3 playlists");

					return;
				}

				// hna kanzido cancion l playlist
				gestorPlaylist.insertarCancionEnPlaylist(playlist.getIdPlaylist(), cancion.getIdAudio());

				JOptionPane.showMessageDialog(null, "Playlist creada y canción añadida");
			}
		});

		add(btnPlaylist);

		// =========================
		// BUTTON EXPORTAR
		// =========================

		JButton btnExportar = new JButton("Exportar");

		btnExportar.setBounds(150, 355, 120, 25);

		Estilo.estiloBoton(btnExportar);

		btnExportar.setVisible(false);

		btnExportar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				GestorFicheros gestorFicheros = new GestorFicheros();

				String texto = cancion.getTitulo() + ";" + musico.getNombreArtista() + ";" + album.getTitulo() + ";"
						+ album.getGenero();

				gestorFicheros.actualizarFichero(texto);

				JOptionPane.showMessageDialog(null, "Canción exportada correctamente");
			}
		});

		add(btnExportar);

		// =========================
		// BUTTON MENU
		// =========================

		JButton btnMen = new JButton("Menú");

		btnMen.setBounds(20, 320, 88, 25);

		Estilo.estiloBoton(btnMen);

		btnMen.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				boolean visible = btnExportar.isVisible();

				btnExportar.setVisible(!visible);
			}
		});

		add(btnMen);

		// =========================
		// BUTTON ANTERIOR
		// =========================

		JButton btn_cancionAnterior = new JButton("<");

		btn_cancionAnterior.setBounds(130, 320, 45, 25);

		btn_cancionAnterior.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido
				controladorSonido.pausar();

				// hna kancheckiw wach kayna cancion 9bel
				if (indiceCancion > 0) {

					ventanaPrincipal.cambiarPanel(new PanelReproduccionMusica(ventanaPrincipal, clienteActual, musico,
							album, canciones, indiceCancion - 1));

				} else {

					JOptionPane.showMessageDialog(null, "No hay canción anterior");
				}
			}
		});

		add(btn_cancionAnterior);

		// =========================
		// BUTTON PLAY / PAUSE
		// =========================

		JButton btn_play = new JButton("Play");

		btn_play.setBounds(205, 320, 90, 25);

		Estilo.estiloBoton(btn_play);

		btn_play.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kancheckiw wach bouton fih Play
				if (btn_play.getText().equals("Play")) {

					// hna kanbdlo texte l Pause
					btn_play.setText("Pause");

					// hna ila cliente FREE kanbano annonce
					if (!clienteActual.isEsPremium()) {

						mostrarAnuncio();
					}

					// hna kanreproduciw cancion
					controladorSonido.reproducir();

					// hna kanbdaw timer
					timer.start();

				} else {

					// hna kanرجعو texte l Play
					btn_play.setText("Play");

					// hna kan7bso sonido
					controladorSonido.pausar();

					// hna kan7bso timer
					timer.stop();
				}
			}
		});

		add(btn_play);

		// =========================
		// BUTTON SIGUIENTE
		// =========================

		JButton btn_cancionSiguinte = new JButton(">");

		btn_cancionSiguinte.setBounds(325, 320, 45, 25);

		btn_cancionSiguinte.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kan7bso sonido
				controladorSonido.pausar();

				// hna kancheckiw wach kayna cancion mor
				if (indiceCancion < canciones.size() - 1) {

					// hna ila cliente FREE kanbano annonce
					if (!clienteActual.isEsPremium()) {

						mostrarAnuncio();
					}

					// hna kanmchiw l cancion li mor
					ventanaPrincipal.cambiarPanel(new PanelReproduccionMusica(ventanaPrincipal, clienteActual, musico,
							album, canciones, indiceCancion + 1));

				} else {

					JOptionPane.showMessageDialog(null, "No hay canción siguiente");
				}
			}
		});

		add(btn_cancionSiguinte);

		// =========================
		// BUTTON FAVORITO
		// =========================

		JButton btn_favorito = new JButton("Favorito");

		btn_favorito.setBounds(395, 320, 105, 25);

		Estilo.estiloBoton(btn_favorito);

		btn_favorito.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				GestorPlaylist gestorPlaylist = new GestorPlaylist();

				Playlist playlist = new Playlist();

				playlist.setIdCleinte(clienteActual.getIdUsuario());

				gestorPlaylist.anadirPlayFavourite(playlist, PanelReproduccionMusica.this.cancion);

				JOptionPane.showMessageDialog(null, "Canción añadida a favoritos correctamente!");
			}
		});

		add(btn_favorito);
	}

	// =========================
	// METHOD ANUNCIO
	// =========================

	// hna kanbano annonce dyal cliente FREE
	private void mostrarAnuncio() {

		ImageIcon anuncio = new ImageIcon("Multimedia/enuncios/enunciado.jpg");

		JOptionPane.showMessageDialog(null, "", "Spotify FREE", JOptionPane.INFORMATION_MESSAGE, anuncio);
	}
}
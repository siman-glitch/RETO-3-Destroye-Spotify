package spotify.vistas.paneles.cliente.menu;

import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

import spotify.vistas.paneles.cliente.login.PanelLogin;
import spotify.vistas.paneles.cliente.musica.PanelArtistas;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.cliente.playlist.PanelPlaylist;
import spotify.vistas.paneles.cliente.podcast.PanelPodcasters;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;
import spotify.modelo.pojos.Cliente;

public class PanelMenu extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;
	private Cliente clienteActual;
	

	public PanelMenu(VentanaPrincipal ventanaprincipal, Cliente clienteActual) {

		this.ventanaprincipal = ventanaprincipal;
		this.clienteActual = clienteActual;

		// background dyal panel
		Estilo.aplicarFondo(this);

		// ana اللي غادي نحدد positions b yeddi
		setLayout(null);

		// header fo9
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		// =========================
		// BUTTON ATRAS
		// =========================

		JButton btn_Atras = new JButton("Atrás");

		// style dyal button
		Estilo.estiloBoton(btn_Atras);

		// position + size
		btn_Atras.setBounds(45, 75, 140, 38);

		// action dyal click
		btn_Atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// الرجوع ل login
				ventanaprincipal.cambiarPanel(new PanelLogin(ventanaprincipal));
			}
		});

		add(btn_Atras);

		// =========================
		// BUTTON PERFIL
		// =========================

		JButton btnPerfil = new JButton("Perfil");

		// style dyal button
		Estilo.estiloBoton(btnPerfil);

		// position + size
		btnPerfil.setBounds(315, 75, 140, 38);

		// action dyal click
		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// المشي ل profile
				ventanaprincipal.cambiarPanel(
						new PanelPerfil(ventanaprincipal, clienteActual));
			}
		});

		add(btnPerfil);

		// =========================
		// TITLE MENU
		// =========================

		JLabel lblMenu = new JLabel("Menú");

		// style dyal titre
		Estilo.estiloTitulo(lblMenu);

		// position + size
		lblMenu.setBounds(195, 145, 140, 40);

		add(lblMenu);

		// =========================
		// BUTTON DESCUBRIR MUSICA
		// =========================

		JButton btnDescubrirMusica = new JButton("Descubrir música");
		btnDescubrirMusica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelArtistas(ventanaprincipal,clienteActual));
				
				
			}
		});

		// style dyal button
		Estilo.estiloBoton(btnDescubrirMusica);

		// position + size
		btnDescubrirMusica.setBounds(140, 220, 220, 42);

		add(btnDescubrirMusica);

		// =========================
		// BUTTON PODCAST
		// =========================

		JButton btnDescubrirPodcast = new JButton("Descubrir Podcast");
		btnDescubrirPodcast.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				ventanaprincipal.cambiarPanel(
					new PanelPodcasters(ventanaprincipal,clienteActual));
			}
		});

		// style dyal button
		Estilo.estiloBoton(btnDescubrirPodcast);

		// position + size
		btnDescubrirPodcast.setBounds(140, 275, 220, 42);

		add(btnDescubrirPodcast);

		// =========================
		// BUTTON PLAYLIST
		// =========================

		JButton btnMisPlaylist = new JButton("Mis Playlist");
		btnMisPlaylist.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelPlaylist(ventanaprincipal, clienteActual));
			}
		});

		// style dyal button
		Estilo.estiloBoton(btnMisPlaylist);

		// position + size
		btnMisPlaylist.setBounds(140, 330, 220, 42);

		add(btnMisPlaylist);

		// =========================
		// FOOTER
		// =========================

		JPanel footerMenu = Estilo.crearFooter();
		// position dyal footer
		footerMenu.setBounds(0, 440, 500, 45);
		add(footerMenu);
	}
}
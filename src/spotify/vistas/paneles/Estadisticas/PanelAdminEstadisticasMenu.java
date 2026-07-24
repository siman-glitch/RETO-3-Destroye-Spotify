package spotify.vistas.paneles.Estadisticas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import spotify.vistas.paneles.admin.login.PanelAdmin;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminEstadisticasMenu extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	public PanelAdminEstadisticasMenu(VentanaPrincipal ventanaprincipal) {
		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);
		setLayout(null);

		JPanel header = Estilo.crearHeader("Estadisticas");
		add(header);

		// hna button dyal canciones favoritas
		JButton btnCanciones = new JButton("Canciones Favoritas");
		Estilo.estiloBoton(btnCanciones);
		btnCanciones.setBounds(120, 100, 260, 45);

		btnCanciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticas(ventanaprincipal, "CANCIONES"));
			}
		});

		add(btnCanciones);

		// hna button dyal podcasts favoritos
		JButton btnPodcasts = new JButton("Podcasts Favoritos");
		Estilo.estiloBoton(btnPodcasts);
		btnPodcasts.setBounds(120, 170, 260, 45);

		btnPodcasts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticas(ventanaprincipal, "PODCASTS"));
			}
		});

		add(btnPodcasts);

		// hna button dyal audios mas escuchados
		JButton btnAudios = new JButton("Audios Mas Escuchados");
		Estilo.estiloBoton(btnAudios);
		btnAudios.setBounds(120, 240, 260, 45);

		btnAudios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticas(ventanaprincipal, "AUDIOS"));
			}
		});

		add(btnAudios);

		// hna button dyal playlists favoritas
		JButton btnPlaylists = new JButton("Playlist Favoritas");
		Estilo.estiloBoton(btnPlaylists);
		btnPlaylists.setBounds(120, 310, 260, 45);

		btnPlaylists.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticas(ventanaprincipal, "PLAYLISTS"));
			}
		});

		add(btnPlaylists);

		// hna kanrj3o l panel admin
		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);
		btnAtras.setBounds(120, 380, 260, 45);

		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdmin(ventanaprincipal));
			}
		});

		add(btnAtras);

		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}
}
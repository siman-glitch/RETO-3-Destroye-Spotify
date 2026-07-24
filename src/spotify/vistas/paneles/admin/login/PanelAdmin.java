package spotify.vistas.paneles.admin.login;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import spotify.vistas.paneles.Estadisticas.PanelAdminEstadisticasMenu;
import spotify.vistas.paneles.admin.musica.PanelMenuMusica;
import spotify.vistas.paneles.admin.podcaast.PanelPodcastMenu;
import spotify.vistas.paneles.cliente.login.PanelLogin;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdmin extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	public PanelAdmin(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna style noir spotify
		Estilo.aplicarFondo(this);

		// hna ana li ghadi n7dd positions
		setLayout(null);

		// header dyal admin
		JPanel header = Estilo.crearHeader("Panel Admin");
		add(header);

		// hna button dyal gestion musica
		JButton btnMusica = new JButton("Gestionar Música");
		Estilo.estiloBoton(btnMusica);
		btnMusica.setBounds(140, 110, 220, 45);

		btnMusica.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelMenuMusica(ventanaprincipal));
			}
		});

		add(btnMusica);

		// hna button dyal gestion podcast
		JButton btnPodcast = new JButton("Gestionar Podcast");
		Estilo.estiloBoton(btnPodcast);
		btnPodcast.setBounds(140, 180, 220, 45);

		btnPodcast.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelPodcastMenu(ventanaprincipal));
			}
		});

		add(btnPodcast);

		// hna button dyal estadisticas
		JButton btnEstadisticas = new JButton("Estadísticas");
		Estilo.estiloBoton(btnEstadisticas);
		btnEstadisticas.setBounds(140, 250, 220, 45);

		btnEstadisticas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticasMenu(ventanaprincipal));
			}
		});

		add(btnEstadisticas);

		// hna button bach nsdo session
		JButton btnLogout = new JButton("Cerrar sesión");
		Estilo.estiloBoton(btnLogout);
		btnLogout.setBounds(140, 320, 220, 45);

		btnLogout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelLogin(ventanaprincipal));
			}
		});

		add(btnLogout);

		// footer
		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}
}
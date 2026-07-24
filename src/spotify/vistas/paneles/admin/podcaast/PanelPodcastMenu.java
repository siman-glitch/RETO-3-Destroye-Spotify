package spotify.vistas.paneles.admin.podcaast;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import spotify.vistas.paneles.admin.login.PanelAdmin;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelPodcastMenu extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	public PanelPodcastMenu(VentanaPrincipal ventanaprincipal) {
		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style dyal panel
		Estilo.aplicarFondo(this);
		setLayout(null);

		// header
		JPanel header = Estilo.crearHeader("Gestión Podcast");
		add(header);

		// boton gestionar creadores podcast
		JButton btnCreadores = new JButton("Gestionar Podcasters");
		Estilo.estiloBoton(btnCreadores);
		btnCreadores.setBounds(120, 140, 250, 45);

		btnCreadores.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// hna ghadi nmchiw l panel creadores podcast
				ventanaprincipal.cambiarPanel(new PanelAdminPodcaster(ventanaprincipal));
			}
		});

		add(btnCreadores);

		// boton gestionar episodios podcast
		JButton btnEpisodios = new JButton("Gestionar Podcasts");
		Estilo.estiloBoton(btnEpisodios);
		btnEpisodios.setBounds(120, 220, 250, 45);

		btnEpisodios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// hna ghadi nmchiw l panel episodios podcast
				ventanaprincipal.cambiarPanel(new PanelAdminPodcast(ventanaprincipal));
			}
		});

		add(btnEpisodios);

		// boton atras
		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);
		btnAtras.setBounds(120, 300, 250, 45);

		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// hna kanrj3o l panel admin
				ventanaprincipal.cambiarPanel(new PanelAdmin(ventanaprincipal));
			}
		});

		add(btnAtras);

		// footer
		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}
}
package spotify.vistas.paneles.admin.musica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

import spotify.vistas.paneles.admin.login.PanelAdmin;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelMenuMusica extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	public PanelMenuMusica(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style dyal panel
		Estilo.aplicarFondo(this);
		setLayout(null);

		// header
		JPanel header = Estilo.crearHeader("Gestión Música");
		add(header);

		// boton gestionar artistas
		JButton btnArtistas = new JButton("Gestionar Artistas");
		Estilo.estiloBoton(btnArtistas);
		btnArtistas.setBounds(120, 110, 250, 45);

		btnArtistas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna ghadi nmchiw l panel admin artistas
				ventanaprincipal.cambiarPanel(new PanelAdminArtistas(ventanaprincipal));
			}
		});

		add(btnArtistas);

		// boton gestionar albumes
		JButton btnAlbumes = new JButton("Gestionar Álbumes");
		Estilo.estiloBoton(btnAlbumes);
		btnAlbumes.setBounds(120, 190, 250, 45);

		btnAlbumes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna ghadi nmchiw l panel admin albumes
				ventanaprincipal.cambiarPanel(new PanelAdminAlbumes(ventanaprincipal));
			}
		});

		add(btnAlbumes);

		// boton gestionar canciones
		JButton btnCanciones = new JButton("Gestionar Canciones");
		Estilo.estiloBoton(btnCanciones);
		btnCanciones.setBounds(120, 270, 250, 45);

		btnCanciones.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna ghadi nmchiw l panel admin canciones
				ventanaprincipal.cambiarPanel(new PanelAdminCanciones(ventanaprincipal));
			}
		});

		add(btnCanciones);

		// boton atras
		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);
		btnAtras.setBounds(120, 350, 250, 45);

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
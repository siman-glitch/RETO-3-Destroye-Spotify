package spotify.vistas.paneles.cliente.musica;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;

import spotify.gestores.cliente.musica.GestorMusica;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Musico;
import spotify.vistas.paneles.cliente.menu.PanelMenu;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class PanelArtistas extends JPanel {

	private static final long serialVersionUID = 1L;

	// hna variables li ghadi nحتاجو f panel
	private VentanaPrincipal ventanaPrincipal;
	private Cliente clienteActual;

	public PanelArtistas(VentanaPrincipal ventanaPrincipal, Cliente clienteActual) {

		// hna kanخزنو ventana + cliente actuel
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;

		// hna kanطبقو background noir dyal spotify
		Estilo.aplicarFondo(this);

		// hna positioning manuel
		setLayout(null);

		// ================= HEADER =================

		// hna header dyal app
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		// ================= BUTTON ATRAS =================

		// hna button atràs
		JButton btn_atras = new JButton("Atrás");

		// hna style dyal button
		Estilo.estiloBoton(btn_atras);

		// hna position dyal button
		btn_atras.setBounds(45, 75, 140, 38);

		// hna ila user clicka ymchi l menu
		btn_atras.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				ventanaPrincipal.cambiarPanel(
						new PanelMenu(ventanaPrincipal, clienteActual)
				);
			}
		});

		// hna kanzido button l panel
		add(btn_atras);

		// ================= BUTTON PERFIL =================

		// hna button profil
		JButton perfil_usuario = new JButton("Perfil");

		// hna style
		Estilo.estiloBoton(perfil_usuario);

		// hna position
		perfil_usuario.setBounds(315, 75, 140, 38);

		// hna ila clicka ymchi l profil
		perfil_usuario.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				ventanaPrincipal.cambiarPanel(
						new PanelPerfil(ventanaPrincipal, clienteActual)
				);
			}
		});

		// hna kanzido button l panel
		add(perfil_usuario);

		// ================= TITLE =================

		// hna titre dyal page
		JLabel artistas_title = new JLabel("Artistas");

		// hna style titre
		Estilo.estiloTitulo(artistas_title);

		// hna position
		artistas_title.setBounds(185, 145, 160, 40);

		// hna kanzido titre
		add(artistas_title);

		// ================= GESTOR =================

		// hna kansawbo gestor bach njibo musicos mn database
		GestorMusica gestorMusica = new GestorMusica();

		// hna kanjibo liste dyal musicos
		ArrayList<Musico> musicos = gestorMusica.getMusicos();

		// hna y dyal awal button
		int y = 210;

		// hna kancheckiw wach kaynin musicos
		if (musicos != null) {

			// hna kandoro 3la kol musico
			for (Musico musico : musicos) {

				// hna kansawbo button b smit artist
				JButton btnMusico = new JButton(
						musico.getNombreArtista()
				);

				// hna style dyal button
				Estilo.estiloBoton(btnMusico);

				// hna position dyal button
				btnMusico.setBounds(140, y, 220, 42);

				// hna ila user clicka 3la artist
				// نمشيو l panel dyal details dyalo
				btnMusico.addActionListener(new ActionListener() {

					public void actionPerformed(ActionEvent e) {

						ventanaPrincipal.cambiarPanel(

								new PanelMusico(
										ventanaPrincipal,
										clienteActual,
										musico
								)
						);
					}
				});

				// hna kanzido button l panel
				add(btnMusico);

				// hna kanهبطو button li jay mn ba3do
				y += 55;
			}
		}

		// ================= FOOTER =================

		// hna footer dyal app
		JPanel footer = Estilo.crearFooter();

		// hna position dyal footer
		footer.setBounds(0, 440, 500, 45);

		// hna kanzido footer
		add(footer);
	}
}
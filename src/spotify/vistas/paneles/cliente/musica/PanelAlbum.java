package spotify.vistas.paneles.cliente.musica;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import spotify.gestores.cliente.musica.GestorMusica;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Musico;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class PanelAlbum extends JPanel {

	private static final long serialVersionUID = 1L;

	// ventana principale
	private VentanaPrincipal ventanaPrincipal;

	// cliente li dar login
	private Cliente clienteActual;

	// album actuel
	private Album album;

	// musico actuel
	private Musico musico;

	/**
	 * Create the panel.
	 */
	public PanelAlbum(VentanaPrincipal ventanaPrincipal, Cliente clienteActual, Musico musico, Album album) {

		// hna kanstokaw les objets li jayin mn panel akhor
		this.ventanaPrincipal = ventanaPrincipal;
		this.clienteActual = clienteActual;
		this.album = album;
		this.musico = musico;

		// background noir
		Estilo.aplicarFondo(this);

		// layout libre
		setLayout(null);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		// =========================
		// BUTTON ATRAS
		// =========================

		JButton btn_Atras = new JButton("Atrás");

		// style dyal button
		Estilo.estiloBoton(btn_Atras);

		// position
		btn_Atras.setBounds(20, 80, 120, 40);

		// click atras => nrj3o l panel musico
		btn_Atras.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				ventanaPrincipal.cambiarPanel(new PanelMusico(ventanaPrincipal, clienteActual, musico));

			}
		});

		add(btn_Atras);

		// =========================
		// BUTTON PERFIL
		// =========================

		JButton btnPerfil = new JButton("Perfil");

		Estilo.estiloBoton(btnPerfil);

		btnPerfil.setBounds(360, 80, 120, 40);

		// ila user clicka perfil
		btnPerfil.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));

			}
		});

		add(btnPerfil);

		// =========================
		// TITRE ALBUM
		// =========================

		JLabel titulo = new JLabel(album.getTitulo());

		// style titre
		Estilo.estiloTitulo(titulo);

		titulo.setBounds(170, 80, 250, 40);

		add(titulo);

		// =========================
		// PANEL CANCIONES
		// =========================

		JLabel lblCanciones = new JLabel("Canciones");

		Estilo.estiloLabel(lblCanciones);

		lblCanciones.setBounds(40, 140, 120, 30);

		add(lblCanciones);

		// panel li fih les chansons
		JPanel panelCanciones = new JPanel();

		panelCanciones.setLayout(null);

		panelCanciones.setBackground(Color.BLACK);

		panelCanciones.setBounds(30, 180, 220, 210);

		add(panelCanciones);

		// =========================
		// JIB CANCIONES MN BDD
		// =========================

		GestorMusica gestorMusica = new GestorMusica();

		ArrayList<Cancion> canciones = gestorMusica.getCanciones(album.getIdAlbum());

		// ila kaynin chansons
		if (canciones != null) {

			// position verticale
			int y = 10;

			// ndoro 3la kol cancion
			for (Cancion cancion : canciones) {

				// button dyal cancion
				JButton btnCancion = new JButton(cancion.getTitulo());

				// style button
				Estilo.estiloBoton(btnCancion);

				// position
				btnCancion.setBounds(10, y, 180, 32);

				// nzido button l panel
				panelCanciones.add(btnCancion);

				// nzido espace
				y += 40;

				// ila user clicka 3la cancion
				btnCancion.addActionListener(new ActionListener() {

					public void actionPerformed(ActionEvent e) {

						// hna kansifto liste kamla dyal canciones
						// w kansifto position dyal cancion li clickina 3liha
						// bach buttons < w > ykhdmo
						ventanaPrincipal.cambiarPanel(new PanelReproduccionMusica(ventanaPrincipal, clienteActual,
								musico, album, canciones, canciones.indexOf(cancion)));

					}
				});
			}
		}

		// =========================
		// IMAGE ALBUM
		// =========================

		try {

			// njibo image
			ImageIcon icon = new ImageIcon(album.getImagen());

			// ila image kayna
			if (icon.getIconWidth() != -1) {

				// convert image
				Image img = icon.getImage();

				// resize image
				Image imgScale = img.getScaledInstance(180, 180, Image.SCALE_SMOOTH);

				// icon finale
				ImageIcon iconFinal = new ImageIcon(imgScale);

				// label image
				JLabel lblImagen = new JLabel(iconFinal);

				lblImagen.setBounds(290, 150, 180, 180);

				add(lblImagen);

			} else {

				JOptionPane.showMessageDialog(null, "Imagen no encontrada");
			}

		} catch (Exception e) {

			JOptionPane.showMessageDialog(null, "Error al cargar imagen");
		}

		// =========================
		// INFOS ALBUM
		// =========================

		JLabel lblTitulo = new JLabel("Título: " + album.getTitulo());

		Estilo.estiloLabel(lblTitulo);

		lblTitulo.setBounds(280, 350, 220, 25);

		add(lblTitulo);

		JLabel lblGenero = new JLabel("Género: " + album.getGenero());

		Estilo.estiloLabel(lblGenero);

		lblGenero.setBounds(280, 375, 220, 25);

		add(lblGenero);

		JLabel lblAnio = new JLabel("Año: " + album.getAnioPublicacion());

		Estilo.estiloLabel(lblAnio);

		lblAnio.setBounds(280, 400, 220, 25);

		add(lblAnio);

		// =========================
		// FOOTER
		// =========================

		JPanel footer = Estilo.crearFooter();

		footer.setBounds(0, 455, 500, 45);

		add(footer);
	}
}
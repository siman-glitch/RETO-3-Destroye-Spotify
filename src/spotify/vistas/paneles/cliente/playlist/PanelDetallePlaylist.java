package spotify.vistas.paneles.cliente.playlist;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.modelo.pojos.Cancion;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Playlist;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelDetallePlaylist extends JPanel {

	private VentanaPrincipal ventanaprincipal;
	private Cliente clienteActual;
	private Playlist MiPlaylist;

	private static final long serialVersionUID = 1L;

	public PanelDetallePlaylist(VentanaPrincipal ventanaprincipal, Cliente clienteActual, Playlist MiPlaylist) {

		this.ventanaprincipal = ventanaprincipal;
		this.clienteActual = clienteActual;
		this.MiPlaylist = MiPlaylist;

		// background dyal panel
		Estilo.aplicarFondo(this);

		// ana اللي غادي nحدد positions b yeddi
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

				// الرجوع l panel playlist
				ventanaprincipal.cambiarPanel(new PanelPlaylist(ventanaprincipal, clienteActual));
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

				// المشي l profile
				ventanaprincipal.cambiarPanel(new PanelPerfil(ventanaprincipal, clienteActual));
			}
		});

		add(btnPerfil);

		// =========================
		// TITULO PLAYLIST
		// =========================

		JLabel lblTitulo = new JLabel(MiPlaylist.getTitulo());
		lblTitulo.setBounds(160, 130, 220, 30);
		lblTitulo.setForeground(Color.GREEN);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
		add(lblTitulo);

		// =========================
		// CANCIONES PLAYLIST
		// =========================

		GestorPlaylist gestorPlaylist = new GestorPlaylist();

		// hna kanjibo canciones dyal playlist
		ArrayList<Cancion> canciones = gestorPlaylist.getCancionesObjetosDePlaylist(
				MiPlaylist.getIdPlaylist()
		);

		int y = 180;

		if (canciones == null || canciones.isEmpty()) {

			JLabel lblVacio = new JLabel("Esta playlist no tiene canciones");
			lblVacio.setBounds(90, y, 320, 30);
			lblVacio.setForeground(Color.WHITE);
			lblVacio.setFont(new Font("Arial", Font.BOLD, 15));
			add(lblVacio);

		} else {

			for (Cancion cancion : canciones) {

				// hna kanbino smiya dyal canción
				JLabel lblCancion = new JLabel(cancion.getTitulo() + " - " + cancion.getDuracion());
				lblCancion.setBounds(60, y, 280, 30);
				lblCancion.setForeground(Color.WHITE);
				lblCancion.setFont(new Font("Arial", Font.BOLD, 14));
				add(lblCancion);

				// hna button bach nmse7o canción mn playlist
				JButton btnBorrar = new JButton("Borrar");
				btnBorrar.setBounds(350, y, 100, 28);
				Estilo.estiloBoton(btnBorrar);

				btnBorrar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {

						// hna kanmse7o canción mn playlist
						gestorPlaylist.borrarCancionDePlaylist(MiPlaylist.getIdPlaylist(),cancion.getIdAudio());

						JOptionPane.showMessageDialog(
								null,
								"Canción borrada de la playlist"
						);

						// hna kanrefreshiw panel bach t7yed canción
						ventanaprincipal.cambiarPanel(
             new PanelDetallePlaylist(ventanaprincipal,clienteActual,MiPlaylist)
						);
					}
				});

				add(btnBorrar);

				y = y + 45;
			}
		}

		// =========================
		// FOOTER
		// =========================

		JPanel footerMenu = Estilo.crearFooter();

		// position dyal footer
		footerMenu.setBounds(0, 440, 500, 45);

		add(footerMenu);
	}
}
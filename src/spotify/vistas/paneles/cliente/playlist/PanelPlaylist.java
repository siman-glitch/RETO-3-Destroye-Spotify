package spotify.vistas.paneles.cliente.playlist;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.gestores.ficheros.GestorFicheros;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Playlist;
import spotify.vistas.paneles.cliente.menu.PanelMenu;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelPlaylist extends JPanel {

	private static final long serialVersionUID = 1L;

	// hna kanخزنو ventana باش nبدلو panels
	private VentanaPrincipal ventanaprincipal;

	// hna kanخزنو cliente li connecta
	private Cliente clienteActual;

	// hna gestor li ghadi ykhdem m3a DAO dyal playlist
	private GestorPlaylist gestorPlaylist;

	public PanelPlaylist(VentanaPrincipal ventanaprincipal, Cliente clienteActual) {

		// hna kan3emro variables dyal class
		this.ventanaprincipal = ventanaprincipal;
		this.clienteActual = clienteActual;

		// IMPORTANT: hna khasna nsawbo gestorPlaylist
		// bach ma ykounch null mlli nclickiw 3la buttons
		this.gestorPlaylist = new GestorPlaylist();

		// background dyal panel
		Estilo.aplicarFondo(this);

		// hna positions b yedna
		setLayout(null);

		// header fo9
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		// =========================
		// BUTTON ATRAS
		// =========================

		JButton btn_Atras = new JButton("Atrás");
		Estilo.estiloBoton(btn_Atras);
		btn_Atras.setBounds(45, 75, 140, 38);

		btn_Atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanرجعو l menu principal dyal cliente
				ventanaprincipal.cambiarPanel(new PanelMenu(ventanaprincipal, clienteActual));
			}
		});

		add(btn_Atras);

		// =========================
		// BUTTON PERFIL
		// =========================

		JButton btnPerfil = new JButton("Perfil");
		Estilo.estiloBoton(btnPerfil);
		btnPerfil.setBounds(315, 75, 140, 38);

		btnPerfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanمشيو l profile dyal cliente
				ventanaprincipal.cambiarPanel(new PanelPerfil(ventanaprincipal, clienteActual));
			}
		});

		add(btnPerfil);

		// =========================
		// BUTTON CREAR NUEVA
		// =========================

		JButton btn_Crearnueva = new JButton("Crear nueva");
		Estilo.estiloBoton(btn_Crearnueva);
		btn_Crearnueva.setBounds(315, 165, 160, 31);

		btn_Crearnueva.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanطلبو mn user ydkhl smiya dyal playlist jdida
				String titulo = JOptionPane.showInputDialog(null, "Nombre de la playlist:");

				// ila user dar cancel ola khla smiya khawya
				if (titulo == null || titulo.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Introduce un nombre válido");
					return;
				}

				// hna kansawbo object playlist jdida
				Playlist nueva = new Playlist();

				// hna kan3tiwha titulo
				nueva.setTitulo(titulo.trim());

				// hna kan7to fecha dyal lyoum
				nueva.setFechaCreacion(java.time.LocalDate.now());

				// hna kanربطو playlist b cliente li connecta
				nueva.setIdCleinte(clienteActual.getIdUsuario());
				// hna kanربطو playlist b cliente li connecta
				nueva.setIdCleinte(clienteActual.getIdUsuario());

				// ila cliente FREE w deja 3ndo 3 playlists
				if (!clienteActual.isEsPremium()&& gestorPlaylist.getMisPlaylist(clienteActual.getIdUsuario()).size() >= 3) {

					JOptionPane.showMessageDialog(null, "Usuario FREE no puede tener mas de 3 playlists");

					return;
				}

				// hna kaninsertiw playlist f database
				gestorPlaylist.insertarPlaylistNueva(nueva);

				// hna kanreloadiw panel bach tbane playlist jdida
				ventanaprincipal.cambiarPanel(new PanelPlaylist(ventanaprincipal, clienteActual));
			}
		});

		add(btn_Crearnueva);

		// =========================
		// BUTTON BORRAR PLAYLIST
		// =========================

		JButton btn_Borrarplaylist = new JButton("Borrar playlist");
		Estilo.estiloBoton(btn_Borrarplaylist);
		btn_Borrarplaylist.setBounds(315, 223, 160, 31);

		btn_Borrarplaylist.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanطلبو mn user ydkhl smiya dyal playlist li bgha ims7
				String titulo = JOptionPane.showInputDialog(null, "Nombre de la playlist a borrar: ");

				// ila user khla smiya khawya ola dar cancel
				if (titulo == null || titulo.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Introduce un nombre válido");
					return;
				}

				// hna kanعيطو l gestor bash يمسح playlist
				boolean borrada = gestorPlaylist.borrarPlaylistPorTitulo(clienteActual.getIdUsuario(), titulo.trim());
				// ila tms7at playlist
				if (borrada) {

					JOptionPane.showMessageDialog(null, "Playlist borrada correctamente");

					// hna kanreloadiw panel bash t7iyd mn screen
					ventanaprincipal.cambiarPanel(new PanelPlaylist(ventanaprincipal, clienteActual));

				} else {

					// ila ma l9inach playlist b dak smiya
					JOptionPane.showMessageDialog(null, "No existe esa playlist");
				}
			}
		});

		add(btn_Borrarplaylist);

		// =========================
		// BUTTON IMPORTAR
		// =========================
		JButton btn_Importar = new JButton("Importar");
		Estilo.estiloBoton(btn_Importar);
		btn_Importar.setBounds(315, 287, 160, 31);

		btn_Importar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanimportiw playlists mn fichero l BBDD
				GestorFicheros gestorFicheros = new GestorFicheros();

				// hna kan9raw fichier w kan3awdo ndkhlou playlists l base de datos
				gestorFicheros.importarPlaylists(clienteActual.getIdUsuario());

				JOptionPane.showMessageDialog(null, "Playlists importadas correctamente");

				// hna kanrefreshiw panel bach ybano playlists jdadin
				ventanaprincipal.cambiarPanel(new PanelPlaylist(ventanaprincipal, clienteActual));
			}
		});

		add(btn_Importar);
		// =========================
		// BUTTON EXPORTAR
		// =========================

		JButton btn_Exportar = new JButton("Exportar");
		Estilo.estiloBoton(btn_Exportar);
		btn_Exportar.setBounds(315, 348, 160, 31);

		btn_Exportar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// hna kanطلبو titulo dyal playlist
				String titulo = JOptionPane.showInputDialog(null, "Nombre de la playlist a exportar:");

				// hna ila user dar cancel ola khla smiya khawya
				if (titulo == null || titulo.trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Introduce un nombre válido");
					return;
				}

				// hna kanjibo playlist mn DB
				Playlist playlist = gestorPlaylist.getPlaylistPorTitulo(clienteActual.getIdUsuario(), titulo.trim());
				// hna ila playlist ma kaynach
				if (playlist == null) {
					JOptionPane.showMessageDialog(null, "No existe esa playlist");
					return;
				}

				// hna kanjibo canciones dyal playlist
				ArrayList<String> canciones = gestorPlaylist.getCancionesDePlaylist(playlist.getIdPlaylist());

				// hna kanexportiw playlist + canciones l fichero
				GestorFicheros gestorFicheros = new GestorFicheros();

				gestorFicheros.exportarPlaylist(playlist, canciones);

				JOptionPane.showMessageDialog(null, "Playlist exportada correctamente");
			}
		});

		add(btn_Exportar);

		// =========================
		// Panel playlist
		// =========================

		// hna kanjibo ga3 playlists dyal cliente li connecta
		ArrayList<Playlist> playlists = gestorPlaylist.getMisPlaylist(clienteActual.getIdUsuario());

		// debug f console bach n3rfo wach kaynin playlists
		System.out.println("ID USER = " + clienteActual.getIdUsuario());
		System.out.println("SIZE PLAYLISTS = " + playlists.size());

		// hna position dyal first playlist panel
		int y = 174;

		// ila kaynin playlists, kanعرضوهم
		if (playlists != null && !playlists.isEmpty()) {

			for (Playlist play : playlists) {

				// hna panel sghir dyal playlist wahda
				JPanel panelPlaylist = new JPanel();
				panelPlaylist.setBounds(25, y, 190, 55);
				panelPlaylist.setLayout(null);
				panelPlaylist.setBackground(Color.BLACK);
				panelPlaylist.setBorder(BorderFactory.createLineBorder(Color.GREEN));

				// hna label dyal titulo dyal playlist
				JLabel label_titulo = new JLabel(play.getTitulo());
				label_titulo.setBounds(20, 18, 150, 20);
				label_titulo.setForeground(Color.WHITE);
				panelPlaylist.add(label_titulo);

				// hna mlli user yclicki 3la playlist,
				// kanمشيو l detalle dyal dik playlist
				panelPlaylist.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {

						ventanaprincipal.cambiarPanel(new PanelDetallePlaylist(ventanaprincipal, clienteActual, play));
					}
				});

				// hna kanزيدو panel f pantalla
				add(panelPlaylist);

				// hna kanهبطو l playlist li moraha
				y += 70;
			}

		} else {

			// ila ma kaynach playlist, kanبينو message f panel
			JLabel lblNoPlaylist = new JLabel("No tienes playlists");
			lblNoPlaylist.setBounds(40, 250, 200, 25);
			lblNoPlaylist.setForeground(Color.WHITE);
			add(lblNoPlaylist);
		}

		// =========================
		// FOOTER
		// =========================

		JPanel footerMenu = Estilo.crearFooter();
		footerMenu.setBounds(0, 440, 500, 45);
		add(footerMenu);

		// hna kanrefreshiw panel
		revalidate();
		repaint();
	}
}
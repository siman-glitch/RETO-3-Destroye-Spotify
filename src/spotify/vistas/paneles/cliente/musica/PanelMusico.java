package spotify.vistas.paneles.cliente.musica;

import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import spotify.gestores.cliente.musica.GestorMusica;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cliente;
import spotify.modelo.pojos.Musico;
import spotify.vistas.paneles.cliente.perfil.PanelPerfil;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;

public class PanelMusico extends JPanel {

	private VentanaPrincipal ventanaPrincipal;
	private Cliente clienteActual;
	private Musico musico;

	private static final long serialVersionUID = 1L;

	public PanelMusico(VentanaPrincipal ventanaPrincipal, Cliente clienteActual, Musico musico) {

		// guardar ventana principal
		this.ventanaPrincipal = ventanaPrincipal;

		// guardar cliente actual
		this.clienteActual = clienteActual;

		// guardar músico seleccionado
		this.musico = musico;

		// layout
		setLayout(null);

		// aplicar fondo
		Estilo.aplicarFondo(this);

		// header
		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		/*========================== BOTÓN ATRÁS ==========================*/

		JButton Button_Atras = new JButton("Atrás");
		Button_Atras.setBounds(33, 66, 99, 32);

		Estilo.estiloBoton(Button_Atras);

		Button_Atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// volver al panel artistas
				ventanaPrincipal.cambiarPanel(new PanelArtistas(ventanaPrincipal, clienteActual));
			}
		});

		add(Button_Atras);

		/*========================== BOTÓN PERFIL ==========================*/

		JButton bouttn_Perfil = new JButton("Perfil");
		bouttn_Perfil.setBounds(320, 66, 99, 32);

		Estilo.estiloBoton(bouttn_Perfil);

		bouttn_Perfil.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaPrincipal.cambiarPanel(new PanelPerfil(ventanaPrincipal, clienteActual));
			}
		});

		add(bouttn_Perfil);

		/*========================== TÍTULO ÁLBUMES ==========================*/

		JLabel lblAlbums = new JLabel("Álbumes");
		lblAlbums.setBounds(40, 125, 180, 40);

		Estilo.estiloTitulo(lblAlbums);

		add(lblAlbums);

		/*========================== NOMBRE ARTISTA ==========================*/

		JLabel label_nombre_Artista = new JLabel(musico.getNombreArtista());
		label_nombre_Artista.setBounds(290, 125, 190, 40);

		Estilo.estiloTitulo(label_nombre_Artista);

		add(label_nombre_Artista);

		/*========================== IMAGEN ARTISTA ==========================*/

		// cargar imagen
		ImageIcon icon = new ImageIcon(musico.getImagen());

		// comprobar imagen
		if (icon.getIconWidth() == -1) {

			JOptionPane.showMessageDialog(null, "Imagen no existe!");

		} else {

			// obtener imagen
			Image img = icon.getImage();

			// escalar imagen
			Image imgScale = img.getScaledInstance(170, 170, Image.SCALE_SMOOTH);

			// crear icon nuevo
			ImageIcon iconFinal = new ImageIcon(imgScale);

			// label imagen
			JLabel lblImagen = new JLabel(iconFinal);

			lblImagen.setBounds(270, 170, 170, 170);

			add(lblImagen);
		}

		/*========================== GÉNERO ==========================*/

		JLabel Genero_label = new JLabel("Género: " + musico.getGenero());
		Genero_label.setBounds(224, 358, 230, 25);

		Estilo.estiloLabel(Genero_label);

		add(Genero_label);

		/*========================== DESCRIPCIÓN ==========================*/

		JLabel Descripcion_artista = new JLabel("Descripción: " + musico.getDescripcion());
		Descripcion_artista.setBounds(224, 394, 260, 25);

		Estilo.estiloLabel(Descripcion_artista);

		add(Descripcion_artista);
		/* ====================================== Panel=============================================== ==========================*/
		/*========================== ÁLBUMES ==========================*/

		// gestor música
		GestorMusica gestorMusica = new GestorMusica();

		// obtener álbumes del músico
		if (musico == null) {
			JOptionPane.showMessageDialog(null, "Musico es null");
			return;
		}
		ArrayList<Album> albumes =gestorMusica.getAlbumes(musico.getIdArtista());
		// posición vertical
		int y = 174;

		// comprobar lista
		if (albumes != null) {

			// recorrer álbumes
			for (Album album : albumes) {

				// panel álbum
				JPanel panelAlbum = new JPanel();

				panelAlbum.setBounds(10, y, 170, 161);

				panelAlbum.setLayout(null);

				panelAlbum.setBackground(Color.BLACK);

				panelAlbum.setBorder(
						BorderFactory.createLineBorder(Color.GREEN));

				/*========================== TÍTULO ==========================*/

				JLabel label_titulo =new JLabel(album.getTitulo());

				label_titulo.setBounds(10, 42, 140, 14);

				label_titulo.setForeground(Color.GREEN);

				panelAlbum.add(label_titulo);
			

				/*========================== AÑO ==========================*/

				JLabel label_anio =new JLabel("Año: " + album.getAnioPublicacion());

				label_anio.setBounds(10, 83, 140, 14);

				label_anio.setForeground(Color.WHITE);

				panelAlbum.add(label_anio);

				/*========================== CANCIONES ==========================*/

				// hna kan7sbo ch7al mn canción kayna f had album
				int totalCanciones =gestorMusica.contarCanciones(album.getIdAlbum());
				
				
				JLabel label_canciones =new JLabel("Canciones: " + totalCanciones);
				label_canciones.setBounds(10, 121, 140, 14);

				label_canciones.setForeground(Color.WHITE);

				panelAlbum.add(label_canciones);

				// añadir panel
				add(panelAlbum);

				
				
				
				panelAlbum.addMouseListener(new MouseAdapter() {
				    @Override
				    public void mouseClicked(MouseEvent e) {
				        ventanaPrincipal.cambiarPanel(
				                new PanelAlbum(
				                        ventanaPrincipal,
				                        clienteActual,
				                        musico,
				                        album
				                )
				        );
				    }
				});
				
				
				
				// siguiente posición
				y += 175;
			}
		}

		/*========================== FOOTER ==========================*/

		JPanel footer = Estilo.crearFooter();

		footer.setBounds(0, 440, 500, 45);

		add(footer);
	}
}
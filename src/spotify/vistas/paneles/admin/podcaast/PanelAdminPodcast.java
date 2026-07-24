package spotify.vistas.paneles.admin.podcaast;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import spotify.gestores.admin.podcast.GestorAdminPodcast;
import spotify.modelo.pojos.Podcast;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminPodcast extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtDuracion;
	private JTextField txtArchivo;
	private JTextField txtColaboradores;
	private JTextField txtIdPodcaster;

	public PanelAdminPodcast(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);

		setLayout(null);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Gestionar Podcast");
		add(header);

		// =========================
		// BOTON ATRAS
		// =========================

		JButton btnAtras = new JButton("Atrás");

		Estilo.estiloBoton(btnAtras);

		btnAtras.setBounds(20, 80, 120, 40);

		btnAtras.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kanrj3o l menu podcast
				ventanaprincipal.cambiarPanel(new PanelPodcastMenu(ventanaprincipal));
			}
		});

		add(btnAtras);

		// =========================
		// LABEL ID
		// =========================

		JLabel lblId = new JLabel("Id Podcast");

		Estilo.estiloLabel(lblId);

		lblId.setBounds(40, 130, 140, 25);

		add(lblId);

		// =========================
		// LABEL NOMBRE
		// =========================

		JLabel lblNombre = new JLabel("Nombre");

		Estilo.estiloLabel(lblNombre);

		lblNombre.setBounds(40, 170, 140, 25);

		add(lblNombre);

		// =========================
		// LABEL DURACION
		// =========================

		JLabel lblDuracion = new JLabel("Duracion");

		Estilo.estiloLabel(lblDuracion);

		lblDuracion.setBounds(40, 210, 140, 25);

		add(lblDuracion);

		// =========================
		// LABEL ARCHIVO
		// =========================

		JLabel lblArchivo = new JLabel("Archivo");

		Estilo.estiloLabel(lblArchivo);

		lblArchivo.setBounds(40, 250, 140, 25);

		add(lblArchivo);

		// =========================
		// LABEL COLABORADORES
		// =========================

		JLabel lblColaboradores = new JLabel("Colaboradores");

		Estilo.estiloLabel(lblColaboradores);

		lblColaboradores.setBounds(40, 290, 140, 25);

		add(lblColaboradores);

		// =========================
		// LABEL ID PODCASTER
		// =========================

		JLabel lblIdPodcaster = new JLabel("Id Podcaster");

		Estilo.estiloLabel(lblIdPodcaster);

		lblIdPodcaster.setBounds(40, 330, 140, 25);

		add(lblIdPodcaster);

		// =========================
		// TEXTFIELD ID
		// =========================

		txtId = new JTextField();

		Estilo.estiloCampo(txtId);

		txtId.setBounds(190, 130, 220, 28);
		add(txtId);

		// =========================
		// TEXTFIELD NOMBRE
		// =========================

		txtNombre = new JTextField();

		Estilo.estiloCampo(txtNombre);

		txtNombre.setBounds(190, 170, 220, 28);
		add(txtNombre);

		// =========================
		// TEXTFIELD DURACION
		// =========================

		txtDuracion = new JTextField();

		Estilo.estiloCampo(txtDuracion);

		txtDuracion.setBounds(190, 210, 220, 28);
		add(txtDuracion);

		// =========================
		// TEXTFIELD ARCHIVO
		// =========================

		txtArchivo = new JTextField();
		Estilo.estiloCampo(txtArchivo);
		txtArchivo.setBounds(190, 250, 220, 28);
		add(txtArchivo);

		// =========================
		// TEXTFIELD COLABORADORES
		// =========================

		txtColaboradores = new JTextField();

		Estilo.estiloCampo(txtColaboradores);

		txtColaboradores.setBounds(190, 290, 220, 28);

		add(txtColaboradores);

		// =========================
		// TEXTFIELD ID PODCASTER
		// =========================

		txtIdPodcaster = new JTextField();

		Estilo.estiloCampo(txtIdPodcaster);

		txtIdPodcaster.setBounds(190, 330, 220, 28);

		add(txtIdPodcaster);

		// =========================
		// BOTON CREAR
		// =========================

		JButton btnCrear = new JButton("Crear");

		Estilo.estiloBoton(btnCrear);

		btnCrear.setBounds(20, 380, 130, 40);

		btnCrear.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kancheckiw campos
				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcast gestor = new GestorAdminPodcast();

				// hna kansaybo object podcast
				Podcast podcast = crearPodcast();

				// hna kanzido podcast
				gestor.insertarPodcast(podcast);

				JOptionPane.showMessageDialog(null, "Podcast creado correctamente");

				// hna kann9iw textfields
				limpiarCampos();
			}
		});

		add(btnCrear);

		// =========================
		// BOTON MODIFICAR
		// =========================

		JButton btnModificar = new JButton("Modificar");

		Estilo.estiloBoton(btnModificar);

		btnModificar.setBounds(175, 380, 130, 40);

		btnModificar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kancheckiw campos
				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcast gestor = new GestorAdminPodcast();

				// hna kansaybo object podcast
				Podcast podcast = crearPodcast();

				// hna kanmodifiw podcast
				gestor.modificarPodcast(podcast);

				JOptionPane.showMessageDialog(null, "Podcast modificado correctamente");

				// hna kann9iw textfields
				limpiarCampos();
			}
		});

		add(btnModificar);

		// =========================
		// BOTON ELIMINAR
		// =========================

		JButton btnEliminar = new JButton("Eliminar");

		Estilo.estiloBoton(btnEliminar);

		btnEliminar.setBounds(330, 380, 130, 40);

		btnEliminar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String idPodcast = txtId.getText().trim();

				// hna kancheckiw id
				if (idPodcast.isEmpty()) {

					JOptionPane.showMessageDialog(null, "Escribe el id podcast");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcast gestor = new GestorAdminPodcast();

				// hna kanmse7o podcast
				gestor.eliminarPodcast(idPodcast);

				JOptionPane.showMessageDialog(null, "Podcast eliminado correctamente");

				// hna kann9iw textfields
				limpiarCampos();
			}
		});

		add(btnEliminar);

		// =========================
		// FOOTER
		// =========================

		JPanel footer = Estilo.crearFooter();

		footer.setBounds(0, 440, 500, 45);

		add(footer);
	}

	// hna kancheckiw campos
	private boolean camposVacios() {

		return txtId.getText().trim().isEmpty()
				||

				txtNombre.getText().trim().isEmpty()

				||

				txtDuracion.getText().trim().isEmpty()

				||

				txtArchivo.getText().trim().isEmpty()

				||

				txtColaboradores.getText().trim().isEmpty()

				||

				txtIdPodcaster.getText().trim().isEmpty();
	}

	// hna kansaybo object podcast
	private Podcast crearPodcast() {

		Podcast podcast = new Podcast();

		podcast.setIdAudio(txtId.getText().trim());

		podcast.setTitulo(txtNombre.getText().trim());

		podcast.setDuracion(Integer.parseInt(txtDuracion.getText().trim()));

		podcast.setArchivo(txtArchivo.getText().trim());

		podcast.setColaboradores(txtColaboradores.getText().trim());

		podcast.setIdPodcaster(txtIdPodcaster.getText().trim());

		return podcast;
	}

	// hna kann9iw textfields
	private void limpiarCampos() {

		txtId.setText("");

		txtNombre.setText("");

		txtDuracion.setText("");

		txtArchivo.setText("");

		txtColaboradores.setText("");

		txtIdPodcaster.setText("");
	}
}
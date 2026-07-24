package spotify.vistas.paneles.admin.podcaast;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import spotify.gestores.admin.podcast.GestorAdminPodcaster;
import spotify.modelo.pojos.Podcaster;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminPodcaster extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtImagen;
	private JTextField txtDescripcion;

	public PanelAdminPodcaster(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);

		setLayout(null);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Gestionar Podcasters");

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

		JLabel lblId = new JLabel("Id Podcaster");

		Estilo.estiloLabel(lblId);

		lblId.setBounds(40, 140, 140, 25);

		add(lblId);

		// =========================
		// LABEL NOMBRE
		// =========================

		JLabel lblNombre = new JLabel("Nombre");

		Estilo.estiloLabel(lblNombre);

		lblNombre.setBounds(40, 190, 140, 25);

		add(lblNombre);

		// =========================
		// LABEL IMAGEN
		// =========================

		JLabel lblImagen = new JLabel("Imagen");

		Estilo.estiloLabel(lblImagen);

		lblImagen.setBounds(40, 240, 140, 25);

		add(lblImagen);

		// =========================
		// LABEL DESCRIPCION
		// =========================

		JLabel lblDescripcion = new JLabel("Descripcion");

		Estilo.estiloLabel(lblDescripcion);

		lblDescripcion.setBounds(40, 290, 140, 25);

		add(lblDescripcion);

		// =========================
		// TEXTFIELD ID
		// =========================

		txtId = new JTextField();

		Estilo.estiloCampo(txtId);

		txtId.setBounds(190, 140, 220, 30);

		add(txtId);

		// =========================
		// TEXTFIELD NOMBRE
		// =========================

		txtNombre = new JTextField();

		Estilo.estiloCampo(txtNombre);

		txtNombre.setBounds(190, 190, 220, 30);

		add(txtNombre);

		// =========================
		// TEXTFIELD IMAGEN
		// =========================

		txtImagen = new JTextField();

		Estilo.estiloCampo(txtImagen);

		txtImagen.setBounds(190, 240, 220, 30);

		add(txtImagen);

		// =========================
		// TEXTFIELD DESCRIPCION
		// =========================

		txtDescripcion = new JTextField();

		Estilo.estiloCampo(txtDescripcion);

		txtDescripcion.setBounds(190, 290, 220, 30);

		add(txtDescripcion);

		// =========================
		// BOTON CREAR
		// =========================

		JButton btnCrear = new JButton("Crear");

		Estilo.estiloBoton(btnCrear);

		btnCrear.setBounds(20, 360, 130, 40);

		btnCrear.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kancheckiw campos
				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcaster gestor = new GestorAdminPodcaster();

				// hna kansaybo object podcaster
				Podcaster podcaster = crearPodcaster();

				// hna kanzido podcaster
				gestor.insertarPodcaster(podcaster);

				JOptionPane.showMessageDialog(null, "Podcaster creado correctamente");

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

		btnModificar.setBounds(175, 360, 130, 40);

		btnModificar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				// hna kancheckiw campos
				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcaster gestor = new GestorAdminPodcaster();

				// hna kansaybo object podcaster
				Podcaster podcaster = crearPodcaster();

				// hna kanmodifiw podcaster
				gestor.modificarPodcaster(podcaster);

				JOptionPane.showMessageDialog(null, "Podcaster modificado correctamente");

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

		btnEliminar.setBounds(330, 360, 130, 40);

		btnEliminar.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String idPodcaster = txtId.getText().trim();

				// hna kancheckiw id
				if (idPodcaster.isEmpty()) {

					JOptionPane.showMessageDialog(null, "Escribe el id podcaster");

					return;
				}

				// hna kansaybo gestor
				GestorAdminPodcaster gestor = new GestorAdminPodcaster();

				// hna kanmse7o podcaster
				gestor.eliminarPodcaster(idPodcaster);

				JOptionPane.showMessageDialog(null, "Podcaster eliminado correctamente");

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

	// hna kancheckiw wach kayn chi campo khawi
	private boolean camposVacios() {

		return txtId.getText().trim().isEmpty()

				||

				txtNombre.getText().trim().isEmpty()

				||

				txtImagen.getText().trim().isEmpty()

				||

				txtDescripcion.getText().trim().isEmpty();
	}

	// hna kansaybo object podcaster
	private Podcaster crearPodcaster() {

		Podcaster podcaster = new Podcaster();

		podcaster.setIdArtista(txtId.getText().trim());

		podcaster.setNombreArtista(txtNombre.getText().trim());

		podcaster.setImagen(txtImagen.getText().trim());

		podcaster.setDescripcion(txtDescripcion.getText().trim());

		return podcaster;
	}

	// hna kann9iw textfields
	private void limpiarCampos() {

		txtId.setText("");

		txtNombre.setText("");

		txtImagen.setText("");

		txtDescripcion.setText("");
	}
}
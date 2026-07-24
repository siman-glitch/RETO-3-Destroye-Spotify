package spotify.vistas.paneles.admin.musica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import spotify.gestores.admin.music.GestorAdminCancion;
import spotify.modelo.pojos.Album;
import spotify.modelo.pojos.Cancion;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminCanciones extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtDuracion;
	private JTextField txtArchivo;
	private JTextField txtIdAlbum;

	public PanelAdminCanciones(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);
		setLayout(null);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Gestionar Canciones");
		add(header);

		// =========================
		// BOTON ATRAS
		// =========================

		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);

		// nfs design dyal cliente
		btnAtras.setBounds(20, 80, 120, 40);

		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// الرجوع ل panel admin musica
				ventanaprincipal.cambiarPanel(new PanelMenuMusica(ventanaprincipal));
			}
		});

		add(btnAtras);

		// =========================
		// LABELS
		// =========================

		JLabel lblId = new JLabel("Id Cancion");
		Estilo.estiloLabel(lblId);
		lblId.setBounds(45, 140, 120, 25);
		add(lblId);

		JLabel lblNombre = new JLabel("Nombre");
		Estilo.estiloLabel(lblNombre);
		lblNombre.setBounds(45, 185, 120, 25);
		add(lblNombre);

		JLabel lblDuracion = new JLabel("Duracion");
		Estilo.estiloLabel(lblDuracion);
		lblDuracion.setBounds(45, 230, 120, 25);
		add(lblDuracion);

		JLabel lblArchivo = new JLabel("Archivo");
		Estilo.estiloLabel(lblArchivo);
		lblArchivo.setBounds(45, 275, 120, 25);
		add(lblArchivo);

		JLabel lblIdAlbum = new JLabel("Id Album");
		Estilo.estiloLabel(lblIdAlbum);
		lblIdAlbum.setBounds(45, 320, 120, 25);
		add(lblIdAlbum);

		// =========================
		// TEXTFIELDS
		// =========================

		txtId = new JTextField();
		Estilo.estiloCampo(txtId);
		txtId.setBounds(180, 140, 240, 28);
		add(txtId);

		txtNombre = new JTextField();
		Estilo.estiloCampo(txtNombre);
		txtNombre.setBounds(180, 185, 240, 28);
		add(txtNombre);

		txtDuracion = new JTextField();
		Estilo.estiloCampo(txtDuracion);
		txtDuracion.setBounds(180, 230, 240, 28);
		add(txtDuracion);

		txtArchivo = new JTextField();
		Estilo.estiloCampo(txtArchivo);
		txtArchivo.setBounds(180, 275, 240, 28);
		add(txtArchivo);

		txtIdAlbum = new JTextField();
		Estilo.estiloCampo(txtIdAlbum);
		txtIdAlbum.setBounds(180, 320, 240, 28);
		add(txtIdAlbum);

		// =========================
		// BOTON CREAR
		// =========================

		JButton btnCrear = new JButton("Crear");
		Estilo.estiloBoton(btnCrear);
		btnCrear.setBounds(25, 380, 130, 38);

		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				GestorAdminCancion gestor = new GestorAdminCancion();

				Cancion cancion = crearCancion();

				gestor.insertarCancion(cancion);

				JOptionPane.showMessageDialog(null, "Canción creada correctamente");

				limpiarCampos();
			}
		});

		add(btnCrear);

		// =========================
		// BOTON MODIFICAR
		// =========================

		JButton btnModificar = new JButton("Modificar");
		Estilo.estiloBoton(btnModificar);
		btnModificar.setBounds(180, 380, 130, 38);

		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {

					JOptionPane.showMessageDialog(null, "Rellena todos los campos");

					return;
				}

				GestorAdminCancion gestor = new GestorAdminCancion();

				Cancion cancion = crearCancion();

				gestor.modificarCancion(cancion);

				JOptionPane.showMessageDialog(null, "Canción modificada correctamente");

				limpiarCampos();
			}
		});

		add(btnModificar);

		// =========================
		// BOTON ELIMINAR
		// =========================

		JButton btnEliminar = new JButton("Eliminar");
		Estilo.estiloBoton(btnEliminar);
		btnEliminar.setBounds(335, 380, 130, 38);

		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String idCancion = txtId.getText().trim();

				if (idCancion.isEmpty()) {

					JOptionPane.showMessageDialog(null, "Escribe el id canción");

					return;
				}

				GestorAdminCancion gestor = new GestorAdminCancion();

				gestor.eliminarCancion(idCancion);

				JOptionPane.showMessageDialog(null, "Canción eliminada correctamente");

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

	// hna kancheckiw wach chi campo khawi
	private boolean camposVacios() {

		return txtId.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()
				|| txtDuracion.getText().trim().isEmpty() || txtArchivo.getText().trim().isEmpty()
				|| txtIdAlbum.getText().trim().isEmpty();
	}

	// hna kansaybo object canción
	private Cancion crearCancion() {

		Cancion cancion = new Cancion();

		cancion.setIdAudio(txtId.getText().trim());

		cancion.setTitulo(txtNombre.getText().trim());

		cancion.setDuracion(Integer.parseInt(txtDuracion.getText().trim()));

		cancion.setArchivo(txtArchivo.getText().trim());

		// hna kansaybo album
		Album album = new Album();

		album.setIdAlbum(txtIdAlbum.getText().trim());

		cancion.setAlbum(album);

		return cancion;
	}

	// hna kann9iw textfields
	private void limpiarCampos() {

		txtId.setText("");
		txtNombre.setText("");
		txtDuracion.setText("");
		txtArchivo.setText("");
		txtIdAlbum.setText("");
	}
}
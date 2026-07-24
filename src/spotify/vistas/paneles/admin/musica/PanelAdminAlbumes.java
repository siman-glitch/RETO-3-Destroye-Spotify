package spotify.vistas.paneles.admin.musica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import spotify.gestores.admin.music.GestorAdminAlbum;
import spotify.modelo.pojos.Album;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminAlbumes extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	private JTextField txtId;
	private JTextField txtTitulo;
	private JTextField txtGenero;
	private JTextField txtAnio;
	private JTextField txtImagen;
	private JTextField txtIdMusico;

	public PanelAdminAlbumes(VentanaPrincipal ventanaprincipal) {

		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);
		setLayout(null);

		// =========================
		// HEADER
		// =========================

		JPanel header = Estilo.crearHeader("Gestionar Álbumes");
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
				ventanaprincipal.cambiarPanel(
						new PanelMenuMusica(ventanaprincipal)
				);
			}
		});

		add(btnAtras);

		// =========================
		// LABELS
		// =========================

		JLabel lblId = new JLabel("Id Album");
		Estilo.estiloLabel(lblId);
		lblId.setBounds(45, 135, 120, 25);
		add(lblId);

		JLabel lblTitulo = new JLabel("Titulo");
		Estilo.estiloLabel(lblTitulo);
		lblTitulo.setBounds(45, 175, 120, 25);
		add(lblTitulo);

		JLabel lblGenero = new JLabel("Genero");
		Estilo.estiloLabel(lblGenero);
		lblGenero.setBounds(45, 215, 120, 25);
		add(lblGenero);

		JLabel lblAnio = new JLabel("Año");
		Estilo.estiloLabel(lblAnio);
		lblAnio.setBounds(45, 255, 120, 25);
		add(lblAnio);

		JLabel lblImagen = new JLabel("Imagen");
		Estilo.estiloLabel(lblImagen);
		lblImagen.setBounds(45, 295, 120, 25);
		add(lblImagen);

		JLabel lblIdMusico = new JLabel("Id Artista");
		Estilo.estiloLabel(lblIdMusico);
		lblIdMusico.setBounds(45, 335, 120, 25);
		add(lblIdMusico);

		// =========================
		// TEXTFIELDS
		// =========================

		txtId = new JTextField();
		Estilo.estiloCampo(txtId);
		txtId.setBounds(180, 135, 240, 28);
		add(txtId);

		txtTitulo = new JTextField();
		Estilo.estiloCampo(txtTitulo);
		txtTitulo.setBounds(180, 175, 240, 28);
		add(txtTitulo);

		txtGenero = new JTextField();
		Estilo.estiloCampo(txtGenero);
		txtGenero.setBounds(180, 215, 240, 28);
		add(txtGenero);

		txtAnio = new JTextField();
		Estilo.estiloCampo(txtAnio);
		txtAnio.setBounds(180, 255, 240, 28);
		add(txtAnio);

		txtImagen = new JTextField();
		Estilo.estiloCampo(txtImagen);
		txtImagen.setBounds(180, 295, 240, 28);
		add(txtImagen);

		txtIdMusico = new JTextField();
		Estilo.estiloCampo(txtIdMusico);
		txtIdMusico.setBounds(180, 335, 240, 28);
		add(txtIdMusico);

		// =========================
		// BOTON CREAR
		// =========================

		JButton btnCrear = new JButton("Crear");
		Estilo.estiloBoton(btnCrear);
		btnCrear.setBounds(25, 385, 130, 35);

		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {

					JOptionPane.showMessageDialog(
							null,
							"Rellena todos los campos"
					);

					return;
				}

				GestorAdminAlbum gestor = new GestorAdminAlbum();

				Album album = crearAlbum();

				gestor.insertarAlbum(album);

				JOptionPane.showMessageDialog(
						null,
						"Álbum creado correctamente"
				);

				limpiarCampos();
			}
		});

		add(btnCrear);

		// =========================
		// BOTON MODIFICAR
		// =========================

		JButton btnModificar = new JButton("Modificar");
		Estilo.estiloBoton(btnModificar);
		btnModificar.setBounds(180, 385, 130, 35);

		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {

					JOptionPane.showMessageDialog(
							null,
							"Rellena todos los campos"
					);

					return;
				}

				GestorAdminAlbum gestor = new GestorAdminAlbum();

				Album album = crearAlbum();

				gestor.modificarAlbum(album);

				JOptionPane.showMessageDialog(
						null,
						"Álbum modificado correctamente"
				);

				limpiarCampos();
			}
		});

		add(btnModificar);

		// =========================
		// BOTON ELIMINAR
		// =========================

		JButton btnEliminar = new JButton("Eliminar");
		Estilo.estiloBoton(btnEliminar);
		btnEliminar.setBounds(335, 385, 130, 35);

		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String idAlbum = txtId.getText().trim();

				if (idAlbum.isEmpty()) {

					JOptionPane.showMessageDialog(
							null,
							"Escribe el id del álbum"
					);

					return;
				}

				GestorAdminAlbum gestor = new GestorAdminAlbum();

				gestor.eliminarAlbum(idAlbum);

				JOptionPane.showMessageDialog(
						null,
						"Álbum eliminado correctamente"
				);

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

		return txtId.getText().trim().isEmpty()
				|| txtTitulo.getText().trim().isEmpty()
				|| txtGenero.getText().trim().isEmpty()
				|| txtAnio.getText().trim().isEmpty()
				|| txtImagen.getText().trim().isEmpty()
				|| txtIdMusico.getText().trim().isEmpty();
	}

	// hna kansaybo object album mn textfields
	private Album crearAlbum() {

		Album album = new Album();

		album.setIdAlbum(txtId.getText().trim());
		album.setTitulo(txtTitulo.getText().trim());
		album.setGenero(txtGenero.getText().trim());
		album.setAnioPublicacion(
				Integer.parseInt(txtAnio.getText().trim())
		);
		album.setImagen(txtImagen.getText().trim());
		album.setIdMusico(txtIdMusico.getText().trim());

		return album;
	}

	// hna kann9iw textfields
	private void limpiarCampos() {

		txtId.setText("");
		txtTitulo.setText("");
		txtGenero.setText("");
		txtAnio.setText("");
		txtImagen.setText("");
		txtIdMusico.setText("");
	}
}
package spotify.vistas.paneles.admin.musica;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import spotify.gestores.admin.music.GestorAdminArtista;
import spotify.modelo.pojos.Musico;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminArtistas extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;

	private JTextField txtId;
	private JTextField txtNombre;
	private JTextField txtImagen;
	private JTextField txtGenero;
	private JTextField txtDescripcion;

	public PanelAdminArtistas(VentanaPrincipal ventanaprincipal) {
		this.ventanaprincipal = ventanaprincipal;

		// hna kan7to style dyal panel
		Estilo.aplicarFondo(this);
		setLayout(null);

		// header
		JPanel header = Estilo.crearHeader("Gestionar Artistas");
		add(header);

		// boton atras
		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);
		btnAtras.setBounds(45, 75, 140, 38);
		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// hna kanrj3o l panel admin musica
				ventanaprincipal.cambiarPanel(new PanelMenuMusica(ventanaprincipal));
			}
		});
		add(btnAtras);

		// labels
		JLabel lblId = new JLabel("Id artista");
		Estilo.estiloLabel(lblId);
		lblId.setBounds(55, 135, 120, 25);
		add(lblId);

		JLabel lblNombre = new JLabel("Nombre");
		Estilo.estiloLabel(lblNombre);
		lblNombre.setBounds(55, 175, 120, 25);
		add(lblNombre);

		JLabel lblImagen = new JLabel("Imagen");
		Estilo.estiloLabel(lblImagen);
		lblImagen.setBounds(55, 215, 120, 25);
		add(lblImagen);

		JLabel lblGenero = new JLabel("Genero");
		Estilo.estiloLabel(lblGenero);
		lblGenero.setBounds(55, 255, 120, 25);
		add(lblGenero);

		JLabel lblDescripcion = new JLabel("Descripcion");
		Estilo.estiloLabel(lblDescripcion);
		lblDescripcion.setBounds(55, 295, 120, 25);
		add(lblDescripcion);

		// campos
		txtId = new JTextField();
		Estilo.estiloCampo(txtId);
		txtId.setBounds(185, 135, 250, 28);
		add(txtId);

		txtNombre = new JTextField();
		Estilo.estiloCampo(txtNombre);
		txtNombre.setBounds(185, 175, 250, 28);
		add(txtNombre);

		txtImagen = new JTextField();
		Estilo.estiloCampo(txtImagen);
		txtImagen.setBounds(185, 215, 250, 28);
		add(txtImagen);

		txtGenero = new JTextField();
		Estilo.estiloCampo(txtGenero);
		txtGenero.setBounds(185, 255, 250, 28);
		add(txtGenero);

		txtDescripcion = new JTextField();
		Estilo.estiloCampo(txtDescripcion);
		txtDescripcion.setBounds(185, 295, 250, 28);
		add(txtDescripcion);

		// boton crear
		JButton btnCrear = new JButton("Crear");
		Estilo.estiloBoton(btnCrear);
		btnCrear.setBounds(35, 350, 130, 35);
		btnCrear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {
					JOptionPane.showMessageDialog(null, "Rellena todos los campos");
					return;
				}

				GestorAdminArtista gestor = new GestorAdminArtista();
				Musico musico = crearMusicoDesdeCampos();

				gestor.insertarArtista(musico);

				JOptionPane.showMessageDialog(null, "Artista creado correctamente");
				limpiarCampos();
			}
		});
		add(btnCrear);

		// boton modificar
		JButton btnModificar = new JButton("Modificar");
		Estilo.estiloBoton(btnModificar);
		btnModificar.setBounds(185, 350, 130, 35);
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (camposVacios()) {
					JOptionPane.showMessageDialog(null, "Rellena todos los campos");
					return;
				}

				GestorAdminArtista gestor = new GestorAdminArtista();
				Musico musico = crearMusicoDesdeCampos();

				gestor.modificarArtista(musico);

				JOptionPane.showMessageDialog(null, "Artista modificado correctamente");
				limpiarCampos();
			}
		});
		add(btnModificar);

		// boton eliminar
		JButton btnEliminar = new JButton("Eliminar");
		Estilo.estiloBoton(btnEliminar);
		btnEliminar.setBounds(335, 350, 130, 35);
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				String idArtista = txtId.getText().trim();

				if (idArtista.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Escribe el id del artista");
					return;
				}

				GestorAdminArtista gestor = new GestorAdminArtista();
				gestor.eliminarArtista(idArtista);

				JOptionPane.showMessageDialog(null, "Artista eliminado correctamente");
				limpiarCampos();
			}
		});
		add(btnEliminar);

		// footer
		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}

	// hna kancheckiw wach chi campo khawi
	private boolean camposVacios() {
		return txtId.getText().trim().isEmpty()
				|| txtNombre.getText().trim().isEmpty()
				|| txtImagen.getText().trim().isEmpty()
				|| txtGenero.getText().trim().isEmpty()
				|| txtDescripcion.getText().trim().isEmpty();
	}

	// hna kansaybo object musico mn campos
	private Musico crearMusicoDesdeCampos() {
		Musico musico = new Musico();

		musico.setIdArtista(txtId.getText().trim());
		musico.setNombreArtista(txtNombre.getText().trim());
		musico.setImagen(txtImagen.getText().trim());
		musico.setGenero(txtGenero.getText().trim());
		musico.setDescripcion(txtDescripcion.getText().trim());

		return musico;
	}

	// hna kanmse7o campos mn panel
	private void limpiarCampos() {
		txtId.setText("");
		txtNombre.setText("");
		txtImagen.setText("");
		txtGenero.setText("");
		txtDescripcion.setText("");
	}
}
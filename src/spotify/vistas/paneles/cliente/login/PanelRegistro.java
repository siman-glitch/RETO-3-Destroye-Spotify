package spotify.vistas.paneles.cliente.login;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import spotify.gestores.cliente.logincliente.GestorClientes;
import spotify.modelo.pojos.Cliente;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class PanelRegistro extends JPanel {
	
	private VentanaPrincipal ventanaprincipal;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;

	public PanelRegistro(VentanaPrincipal ventanaprincipal) {
		this.ventanaprincipal = ventanaprincipal;

		Estilo.aplicarFondo(this);
		setLayout(null);

		JPanel header = Estilo.crearHeader("Spotify Music");
		add(header);

		JPanel footer = Estilo.crearFooter();
		add(footer);
		
		JButton ButtonAtras = new JButton("Atrás");
		Estilo.estiloBoton(ButtonAtras);
		ButtonAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelLogin(ventanaprincipal));
			}
		});
		ButtonAtras.setBounds(0, 62, 80, 32);
		add(ButtonAtras);
		
		JLabel NombreUsuario = new JLabel("Nombre:");
		Estilo.estiloLabel(NombreUsuario);
		NombreUsuario.setBounds(96, 97, 145, 20);
		add(NombreUsuario);
		
		JLabel ApellidoUsuario = new JLabel("Apellidos:");
		Estilo.estiloLabel(ApellidoUsuario);
		ApellidoUsuario.setBounds(96, 121, 145, 20);
		add(ApellidoUsuario);
		
		JLabel usuario = new JLabel("Usuario:");
		Estilo.estiloLabel(usuario);
		usuario.setBounds(102, 146, 108, 20);
		add(usuario);
		
		JLabel contrasena = new JLabel("Contraseña:");
		Estilo.estiloLabel(contrasena);
		contrasena.setBounds(85, 173, 145, 20);
		add(contrasena);
		
		JLabel ConfirmarContrasena = new JLabel("Confirmar contraseña:");
		Estilo.estiloLabel(ConfirmarContrasena);
		ConfirmarContrasena.setBounds(37, 196, 188, 20);
		add(ConfirmarContrasena);
		
		JLabel Fechanaciemiento = new JLabel("Fecha nacimiento:");
		Estilo.estiloLabel(Fechanaciemiento);
		Fechanaciemiento.setBounds(60, 220, 180, 20);
		add(Fechanaciemiento);
		
		JLabel FechaRegistro = new JLabel("Fecha registro:");
		Estilo.estiloLabel(FechaRegistro);
		FechaRegistro.setBounds(75, 251, 155, 20);
		add(FechaRegistro);
		
		JLabel fechaCaducidadPremium = new JLabel("Fecha caducidad premium:");
		Estilo.estiloLabel(fechaCaducidadPremium);
		fechaCaducidadPremium.setBounds(22, 282, 219, 20);
		add(fechaCaducidadPremium);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Español", "Inglés", "Francés", "Árabe"}));
		Estilo.estiloCombo(comboBox);
		comboBox.setBounds(226, 313, 145, 25);
		add(comboBox);
		
		JLabel idiomas = new JLabel("Idioma:");
		Estilo.estiloLabel(idiomas);
		idiomas.setBounds(130, 315, 80, 20);
		add(idiomas);
		
		textField = new JTextField();
		Estilo.estiloCampo(textField);
		textField.setBounds(226, 97, 145, 20);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		Estilo.estiloCampo(textField_1);
		textField_1.setBounds(226, 120, 145, 22);
		add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		Estilo.estiloCampo(textField_2);
		textField_2.setBounds(226, 145, 145, 22);
		add(textField_2);
		textField_2.setColumns(10);
		
		textField_3 = new JTextField();
		Estilo.estiloCampo(textField_3);
		textField_3.setBounds(226, 173, 145, 20);
		add(textField_3);
		textField_3.setColumns(10);
		
		textField_4 = new JTextField();
		Estilo.estiloCampo(textField_4);
		textField_4.setBounds(226, 196, 145, 20);
		add(textField_4);
		textField_4.setColumns(10);
		
		textField_5 = new JTextField();
		Estilo.estiloCampo(textField_5);
		textField_5.setBounds(226, 220, 145, 20);
		add(textField_5);
		textField_5.setColumns(10);
		
		textField_6 = new JTextField();
		Estilo.estiloCampo(textField_6);
		textField_6.setBounds(226, 247, 145, 25);
		add(textField_6);
		textField_6.setColumns(10);
		textField_6.setText(LocalDate.now().toString());
		textField_6.setEditable(false);
		
		textField_7 = new JTextField();
		Estilo.estiloCampo(textField_7);
		textField_7.setBounds(226, 283, 145, 22);
		add(textField_7);
		textField_7.setColumns(10);
		textField_7.setEditable(false);
		
		JButton ButtonGuardar = new JButton("Guardar");
		Estilo.estiloBoton(ButtonGuardar);
		ButtonGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String nombre = textField.getText().trim();
					String apellido = textField_1.getText().trim();
					String nombreUsuario = textField_2.getText().trim();
					String contrasenaTexto = textField_3.getText().trim();
					String confirmarContrasena = textField_4.getText().trim();
					String fechaNacimientoTexto = textField_5.getText().trim();
					String fechaRegistroTexto = textField_6.getText().trim();
					String fechaPremiumTexto = textField_7.getText().trim();
					
					if (nombre.isEmpty() || apellido.isEmpty() || nombreUsuario.isEmpty()
							|| contrasenaTexto.isEmpty() || confirmarContrasena.isEmpty()
							|| fechaNacimientoTexto.isEmpty()) {
						
						JOptionPane.showMessageDialog(null,
								"Debes rellenar todos los campos obligatorios.",
								"Campos vacíos",
								JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if (!contrasenaTexto.equals(confirmarContrasena)) {
						JOptionPane.showMessageDialog(null,
								"Las contraseñas no coinciden.",
								"Error de contraseña",
								JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoTexto);
					LocalDate fechaRegistro = LocalDate.parse(fechaRegistroTexto);
					
					LocalDate fechaCaducidadPremium = null;
					if (!fechaPremiumTexto.isEmpty()) {
						fechaCaducidadPremium = LocalDate.parse(fechaPremiumTexto);
					}
					
					String idiomaSeleccionado = comboBox.getSelectedItem().toString();
					String idioma = "";

					if (idiomaSeleccionado.equals("Español")) {
						idioma = "ES";
					} else if (idiomaSeleccionado.equals("Inglés")) {
						idioma = "EN";
					} else if (idiomaSeleccionado.equals("Francés")) {
						idioma = "FR";
					} else if (idiomaSeleccionado.equals("Árabe")) {
						idioma = "AR";
					}
					
					Cliente cliente = new Cliente();
					cliente.setNombre(nombre);
					cliente.setApellido(apellido);
					cliente.setUsuario(nombreUsuario);
					cliente.setContrasena(contrasenaTexto);
					cliente.setFechaNacimiento(fechaNacimiento);
					cliente.setFechaRegistro(fechaRegistro);
					cliente.setFechaFinPremium(fechaCaducidadPremium);
					cliente.setIdioma(idioma);
					
					if (fechaCaducidadPremium != null) {
						cliente.setEsPremium(true);
					} else {
						cliente.setEsPremium(false);
					}
					
					GestorClientes gestorcliente = new GestorClientes();
					gestorcliente.registrarCliente(cliente);
					
					JOptionPane.showMessageDialog(null,
							"Cliente registrado correctamente.",
							"Registro completado",
							JOptionPane.INFORMATION_MESSAGE);
					
				} catch (DateTimeParseException ex) {
					JOptionPane.showMessageDialog(null,
							"Formato de fecha incorrecto.\nDebes escribir la fecha así: yyyy-MM-dd\nEjemplo: 2004-01-24",
							"Error de fecha",
							JOptionPane.ERROR_MESSAGE);
					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null,
							"Ha ocurrido un error al registrar el cliente:\n" + ex.getMessage(),
							"Error",
							JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}
		});
		ButtonGuardar.setBounds(44, 362, 166, 38);
		add(ButtonGuardar);
		
		JButton Bouttn_comprarPremium = new JButton("Comprar Premium");
		Estilo.estiloBoton(Bouttn_comprarPremium);
		Bouttn_comprarPremium.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				LocalDate fechaFinPremium = LocalDate.now().plusYears(1);
				textField_7.setText(fechaFinPremium.toString());
				
				JOptionPane.showMessageDialog(null,
						"Premium activado hasta: " + fechaFinPremium,
						"Premium",
						JOptionPane.INFORMATION_MESSAGE);
			}
		});
		Bouttn_comprarPremium.setBounds(283, 362, 175, 38);
		add(Bouttn_comprarPremium);
	}
}
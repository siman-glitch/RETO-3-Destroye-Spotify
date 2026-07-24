package spotify.vistas.paneles.estilo;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Estilo {

	public static final Color COLOR_FONDO = new Color(18, 18, 18);
	public static final Color COLOR_HEADER = new Color(0, 0, 0);
	public static final Color COLOR_LIME = new Color(100, 255, 0);
	public static final Color COLOR_TEXTO = Color.WHITE;

	public static final Font FONT_LABEL = new Font("Arial", Font.BOLD, 15);
	public static final Font FONT_BOTON = new Font("Arial", Font.BOLD, 15);
	public static final Font FONT_LOGO = new Font("Arial", Font.BOLD, 24);

	public static void aplicarFondo(JPanel panel) {
		panel.setBackground(COLOR_FONDO);
	}

	public static void estiloBoton(JButton boton) {
		boton.setBackground(COLOR_LIME);
		boton.setForeground(Color.BLACK);
		boton.setFocusPainted(false);
		boton.setFont(FONT_BOTON);
	}

	public static void estiloLabel(JLabel label) {
		label.setForeground(COLOR_TEXTO);
		label.setFont(FONT_LABEL);
	}

	public static void estiloCampo(JTextField campo) {
		campo.setFont(new Font("Arial", Font.PLAIN, 14));
	}

	public static void estiloCombo(JComboBox combo) {
		combo.setFont(new Font("Arial", Font.BOLD, 14));
	}

	public static JPanel crearHeader(String titulo) {
		JPanel header = new JPanel();
		header.setLayout(null);
		header.setBackground(COLOR_HEADER);
		header.setBounds(0, 0, 500, 65);

		JLabel logo = new JLabel("♪ " + titulo);
		logo.setForeground(COLOR_LIME);
		logo.setFont(FONT_LOGO);
		logo.setBounds(25, 15, 350, 35);
		header.add(logo);

		return header;
	}

	public static JPanel crearFooter() {
		JPanel footer = new JPanel();
		footer.setLayout(null);
		footer.setBackground(COLOR_HEADER);
		footer.setBounds(0, 445, 500, 45);

		JLabel lblFooter = new JLabel("© Spotify Music");
		estiloLabel(lblFooter);
		lblFooter.setBounds(180, 12, 200, 20);
		footer.add(lblFooter);

		return footer;
	}

	public static void estiloTitulo(JLabel titulo) {

		titulo.setForeground(COLOR_LIME);

		titulo.setFont(new Font("Arial", Font.BOLD, 28));
	}

}
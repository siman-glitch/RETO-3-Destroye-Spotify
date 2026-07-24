package spotify.vistas.paneles.Estadisticas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import spotify.gestores.Estadisticas.GestorEstadisticas;
import spotify.vistas.paneles.estilo.Estilo;
import spotify.vistas.ventanas.VentanaPrincipal;

public class PanelAdminEstadisticas extends JPanel {

	private static final long serialVersionUID = 1L;

	private VentanaPrincipal ventanaprincipal;
	private String tipo;

	public PanelAdminEstadisticas(VentanaPrincipal ventanaprincipal, String tipo) {
		this.ventanaprincipal = ventanaprincipal;
		this.tipo = tipo;

		// hna kan7to style spotify
		Estilo.aplicarFondo(this);
		setLayout(null);

		JPanel header = Estilo.crearHeader("Resultado Estadisticas");
		add(header);

		JButton btnAtras = new JButton("Atrás");
		Estilo.estiloBoton(btnAtras);
		btnAtras.setBounds(20, 80, 120, 40);

		btnAtras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ventanaprincipal.cambiarPanel(new PanelAdminEstadisticasMenu(ventanaprincipal));
			}
		});

		add(btnAtras);

		JLabel lblTitulo = new JLabel(getTitulo());
		lblTitulo.setBounds(150, 130, 300, 30);
		lblTitulo.setForeground(Color.GREEN);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		add(lblTitulo);

		JTextArea areaResultados = new JTextArea();
		areaResultados.setEditable(false);
		areaResultados.setBackground(Color.BLACK);
		areaResultados.setForeground(Color.WHITE);
		areaResultados.setFont(new Font("Arial", Font.BOLD, 14));
		areaResultados.setLineWrap(true);
		areaResultados.setWrapStyleWord(true);

		GestorEstadisticas gestor = new GestorEstadisticas();
		ArrayList<String> datos = getDatos(gestor);

		if (datos == null || datos.isEmpty()) {
			areaResultados.setText("No hay datos");
		} else {
			for (String linea : datos) {
				areaResultados.append(linea + "\n\n");
			}
		}

		JScrollPane scroll = new JScrollPane(areaResultados);
		scroll.setBounds(45, 175, 410, 245);
		add(scroll);

		JPanel footer = Estilo.crearFooter();
		footer.setBounds(0, 440, 500, 45);
		add(footer);
	}

	// hna kanjibo titulo 3la 7sab type
	private String getTitulo() {

		if (tipo.equals("CANCIONES")) {
			return "Canciones Favoritas";
		}

		if (tipo.equals("PODCASTS")) {
			return "Podcasts Favoritos";
		}

		if (tipo.equals("AUDIOS")) {
			return "Audios Mas Escuchados";
		}

		if (tipo.equals("PLAYLISTS")) {
			return "Playlist Favoritas";
		}

		return "Estadisticas";
	}

	// hna kanjibo datos 3la 7sab type
	private ArrayList<String> getDatos(GestorEstadisticas gestor) {

		if (tipo.equals("CANCIONES")) {
			return gestor.getCancionesFavoritas();
		}

		if (tipo.equals("PODCASTS")) {
			return gestor.getPodcastsFavoritos();
		}

		if (tipo.equals("AUDIOS")) {
			return gestor.getAudiosMasEscuchados();
		}

		if (tipo.equals("PLAYLISTS")) {
			return gestor.getPlaylistsFavoritas();
		}

		return new ArrayList<String>();
	}
}
package spotify.gestores.reproduccion;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import spotify.modelo.pojos.Cancion;
import spotify.modelo.interfaces.Reproducible;

public class ControladorSonido implements Reproducible {
	private ArrayList<Cancion> canciones;
	private int cancionEnReproduccion;
	private Clip cancionEnCurso;

	public ControladorSonido(ArrayList<Cancion> canciones, int cancion) {
		this.canciones = canciones;
		this.cancionEnReproduccion = cancion;
	}

	// hna kanbdlo cancion li khasha tkhdem
	public void setCancionEnReproduccion(int can) {

		pausar();

		if (can >= 0 && can < canciones.size()) {
			cancionEnReproduccion = can;
			reproducir();
		}
	}

	// hna kanreproduciw cancion
	@Override
	public void reproducir() {

		try {

			pausar();

			cancionEnCurso = AudioSystem.getClip();

			File archivo = new File(
					canciones.get(cancionEnReproduccion).getCancion()
			);

			cancionEnCurso.open(
					AudioSystem.getAudioInputStream(archivo)
			);

			cancionEnCurso.start();

			canciones.get(cancionEnReproduccion).setReproduciendo(true);

		} catch (LineUnavailableException | IOException | UnsupportedAudioFileException e) {

			System.out.println("Error reproducir audio - " + e.getMessage());
		}
	}

	// hna kan7bso cancion
	@Override
	public void pausar() {

		try {

			if (cancionEnCurso != null) {
				cancionEnCurso.stop();
				cancionEnCurso.close();
			}

			if (canciones != null && !canciones.isEmpty()) {
				canciones.get(cancionEnReproduccion).setReproduciendo(false);
			}

		} catch (Exception e) {

			System.out.println("Error pausar audio - " + e.getMessage());
		}
	}
}
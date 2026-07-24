package spotify.gestores.ficheros;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;

import spotify.gestores.cliente.playlist.GestorPlaylist;
import spotify.modelo.pojos.Playlist;

public class GestorFicheros {

    /**
     * Añade texto al fichero canciones.txt
     */
    public void actualizarFichero(String textoAActualizar) {

        // hna variable dyal filewriter
        FileWriter fileWriter = null;

        // hna variable dyal printwriter
        PrintWriter printWriter = null;

        try {

            // hna kan7ello canciones.txt
            // true bash ytzad texte f akhir fichier
            fileWriter = new FileWriter( "Ficheros/canciones.txt", true);

            // hna kansawbo printwriter
            printWriter = new PrintWriter(fileWriter);

            // hna kanktbo texte f fichier
            printWriter.println(textoAActualizar);

        } catch (IOException e) {

            // hna ila wa93 moshkil f ktaba
            System.out.println( "Error de escritura en el fichero" );

        } finally {

            // hna kanseddo printwriter
            if (printWriter != null)
                printWriter.close();

            try {

                // hna kanseddo filewriter
                if (fileWriter != null)
                    fileWriter.close();

            } catch (IOException e) {

            }
        }
    }

    /**
     * Añade playlist al fichero misPlaylists.txt
     */
    public void exportarPlaylist(Playlist playlist, ArrayList<String> canciones) {

        FileWriter fileWriter = null;
        PrintWriter printWriter = null;

        try {

            // hna kan7ello misPlaylists.txt
            // true bash ytzad f akhir fichier
            fileWriter = new FileWriter(
                    "Ficheros/misPlaylists.txt",
                    true
            );

            printWriter = new PrintWriter(fileWriter);

            // hna kanktbo titulo dyal playlist
            printWriter.println("Playlist: " + playlist.getTitulo());

            // hna kanktbo canciones dyalha
            printWriter.println("Canciones:");

            for (String cancion : canciones) {
                printWriter.println("- " + cancion);
            }

            // hna espacio bin playlists
            printWriter.println();

        } catch (IOException e) {
            System.out.println("Error exportando playlist");

        } finally {

            if (printWriter != null)
                printWriter.close();

            try {
                if (fileWriter != null)
                    fileWriter.close();

            } catch (IOException e) {
            }
        }
    }
    
    
 // hna kanimportiw playlists mn fichero
    public void importarPlaylists(int idCliente) {

    	BufferedReader br = null;

    	try {

    		GestorPlaylist gestorPlaylist = new GestorPlaylist();

    		// hna kanmse7o playlists l9dam 9bel importar
    		gestorPlaylist.borrarPlaylistsCliente(idCliente);

    		br = new BufferedReader(new FileReader("Ficheros/misPlaylists.txt"));

    		String linea;
    		int idPlaylistActual = 0;

    		while ((linea = br.readLine()) != null) {

    			// hna ila l9ina playlist jdida
    			if (linea.startsWith("Playlist: ")) {

    				String titulo = linea.replace("Playlist: ", "").trim();

    				Playlist playlist = new Playlist();
    				playlist.setTitulo(titulo);
    				playlist.setFechaCreacion(LocalDate.now());
    				playlist.setIdCleinte(idCliente);

    				// hna kaninsertiw playlist w kanakhdo id dyalha
    				idPlaylistActual = gestorPlaylist.insertarPlaylistYDevolverId(playlist);
    			}

    			// hna ila l9ina canción
    			else if (linea.startsWith("- ")) {

    				String nombreCancion = linea.replace("- ", "").trim();

    				// hna kanjibo id dyal canción mn tabla audio
    				String idAudio = gestorPlaylist.getIdAudioPorNombre(nombreCancion);

    				if (idAudio != null && idPlaylistActual != 0) {

    					// hna kanzido canción l playlist
    					gestorPlaylist.insertarCancionEnPlaylist(
    							idPlaylistActual,
    							idAudio
    					);
    				}
    			}
    		}

    	} catch (Exception e) {
    		System.out.println("Error importarPlaylists - " + e.getMessage());

    	} finally {
    		try {
    			if (br != null) br.close();
    		} catch (Exception e) {}
    	}
    }
}
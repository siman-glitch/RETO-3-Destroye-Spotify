package spotify.vistas.ventanas;

import java.awt.HeadlessException;

import javax.swing.JFrame;
import javax.swing.JPanel;

import spotify.vistas.paneles.cliente.login.PanelLogin;

public class VentanaPrincipal extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public VentanaPrincipal() throws HeadlessException {

	    // hna kan3tiw smiya lfintra (titre li kayban fo9)
		setTitle("Spotify");
		
		 // hna kan7ddo l7ajm dyal lfintra (largeur / hauteur)
		setSize(520, 540);	    // hna ila sdditi lfintra, ytsed programme kaml
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    
	    // hna kan7to lfintra f wast screen
	    setLocationRelativeTo(null);
		
	    // 🔥 hna aham haja:
	    // kan9olo lfintra: bda b PanelLogin
	    // yani mli t7ell, ghadi yban login
	    setContentPane(new PanelLogin(this));
	}
	
	
	
	
	public void cambiarPanel(JPanel panel) {

	    // hna kan7ydo panel li kan mabin f lfentra
	    // w kan7to panel jdid
	    // b7al : mn login l menu aw mn menu l perfil
	    setContentPane(panel);

	    // hna kan9olo l Swing belli layout تبدل
	    // khaso y3awd يرتب les composants mn jdid
	    revalidate();

	    // hna kan3awd nrsmo lfentra bach yban panel jdid
	    repaint();

	    // hna kan3awd n3ti ordre l panel jdid bach yrefresha rasso
	    panel.revalidate();

	    // hna panel jdid kay3awd ytrسم mn jdid
	    // hadi hiya li kat7el mochkil dyal panel khawi
	    panel.repaint();
	}
	
	public static void main(String[] args) {
		VentanaPrincipal ventanaprincipal=new VentanaPrincipal();
		ventanaprincipal.setVisible(true);
		
		
		
		
		
	}

	
	
	
	

}

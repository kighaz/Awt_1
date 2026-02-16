package frame;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Test3 extends Frame {

	public Test3() {
		setTitle ("Facebook");
		setVisible(true);
		setSize(1000,900);
		setMenuBar(this.facebook());
		
		
		
		this.addWindowListener(new WindowAdapter() {
	        public void windowClosing(WindowEvent e) {
	            dispose();      // Libère les ressources de la fenêtre
	            System.exit(0); // Arrête la machine virtuelle Java
	        }
	    });
		
		
		// TODO Auto-generated constructor stub
	}

	
	public MenuBar facebook () {
		MenuBar menuBar = new MenuBar ();
		Menu konto = new Menu("Konto");
		MenuItem Freunde = new MenuItem ("Freunde");
		MenuItem Einstellungen = new MenuItem ("Einstellungen");
		MenuItem Webseite = new MenuItem ("Webseite");
		menuBar.add(konto);
		konto.add(Webseite);
		konto.add(Einstellungen);
		konto.add(Freunde);
		
		
		return menuBar;
	}
}

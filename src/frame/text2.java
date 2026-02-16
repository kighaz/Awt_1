package frame;
import java.awt.*;
import java.awt.Event;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class text2 extends Frame {
public text2 () {
	setTitle ("inada");
	setSize(1000, 600);
	setMenuBar (this.fenster());
	setVisible (true);
	this.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            dispose();      // Libère les ressources de la fenêtre
            System.exit(0); // Arrête la machine virtuelle Java
        }
    });
}

 public MenuBar fenster() {
	 MenuBar menuBar = new MenuBar();
	 Menu google = new Menu ("Google");
	 MenuItem such =new MenuItem ("scuhmaschine");
	 
	 menuBar.add(google);
	 google.add(such);
	 
	 return menuBar;
	 
 }
}

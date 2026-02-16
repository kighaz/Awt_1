package frame;
import java.awt.*;
import java.awt.event.*;

public class TestFrame extends Frame {
	public TestFrame() {
	setTitle ("Test Frame");
	setSize(1000, 600);
	setMenuBar (this.getMenuBar());
	setVisible (true);
	this.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            dispose();      // Libère les ressources de la fenêtre
            System.exit(0); // Arrête la machine virtuelle Java
        }
    });
	}
	
	public MenuBar getMenuBar () {
		MenuBar menuBar = new MenuBar ();
		Menu start  = new Menu ("Start");
		Menu inada  = new Menu ("inada");
		MenuItem item1 = new MenuItem ("Item1");
		menuBar.add(start);
		menuBar.add(inada);
		start.add(item1);
		
		return menuBar;
	}
}

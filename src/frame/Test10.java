package frame;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Test10 extends Frame  {

	
	public Test10() {
		
		setTitle("jacque");
		setSize(1000,2000);
		setVisible(true);
		setMenuBar (this.jacque());
		
		
		this.addWindowListener(new WindowAdapter() {
	        public void windowClosing(WindowEvent e) {
	            dispose();      // Libère les ressources de la fenêtre
	            System.exit(0); // Arrête la machine virtuelle Java
	        }
	    });
		// TODO Auto-generated constructor stub
	}
	public MenuBar jacque() {
		MenuBar jacque = new MenuBar();
		Menu art =new Menu("Art");
		MenuItem df = new MenuItem("fruit");
		jacque.add(art);
		art.add(df);
		
		return jacque;
	}
}

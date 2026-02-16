package frame;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Test4 extends Frame{

	public Test4() {
		// TODO Auto-generated constructor stub
		setTitle ("Hianime");
		setSize(1500,1500);
		setMenuBar (this.getMenuBar());
		setVisible (true);
		
		this.addWindowListener(new WindowAdapter() {
	        public void windowClosing(WindowEvent e) {
	            dispose();      // Libère les ressources de la fenêtre
	            System.exit(0); // Arrête la machine virtuelle Java
	        }
	    });
	}

	
	public MenuBar getMenuBar() {
		MenuBar menuBar =new MenuBar();
		Menu sxf = new Menu ("Spy x Family");
		MenuItem video =new MenuItem("Video");
		sxf.add(video);
		
		
		menuBar.add(sxf);
		
		return menuBar ;
		
		
		
	}
}

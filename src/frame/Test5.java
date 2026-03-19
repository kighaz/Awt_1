package frame;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Test5 extends Frame {

	public Test5() {
		// TODO Auto-generated constructor stub
		setTitle("Glasssdoor");
		setVisible(true);
		setSize(2000,2000);
		
		setMenuBar (this.getMenuBar());
		
		this.addWindowListener(new WindowAdapter() {
	        public void windowClosing(WindowEvent e) {
	            dispose();      // Libère les ressources de la fenêtre
	            System.exit(0); // Arrête la machine virtuelle Java
	        }
	    });
	}
public MenuBar getMenuBar() {
	MenuBar menuBar = new MenuBar();
	Menu data = new Menu("Data Science");
	MenuItem python = new MenuItem ("Python");
	MenuItem pandas = new MenuItem ("Pandas");
	MenuItem bi = new MenuItem ("PowerBi");
	menuBar.add(data);
	data.add(python);
	data.add(bi);
	data.add(pandas);
	
	
	return menuBar ;
	
	
}
}

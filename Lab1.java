import javax.swing.JPanel;
import javax.swing.JFrame;
import java.awt.Graphics;
import java.awt.Color;
	
public class Lab1 extends JPanel {
	
	
	@Override
	public void paintComponent(Graphics g){
		
				//Set the color for the text
			g.setColor(Color.BLUE);
			
			g.drawString("Knock, Knock.", 20, 20);
			g.drawString("Who's there?", 20, 40);
			g.drawString("Lettuce.", 20, 60);
			g.drawString("Lettuce who?", 20, 80);
			g.drawString("Lettuce in, it's cold out here!", 20, 100);
	}
	
	public static void main(String [] args) {
		JFrame window = new JFrame();
		
		window.setSize(400, 400); //Set window size
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setContentPane(new Lab1());
		window.setVisible(true);
		
	}
}
				
	
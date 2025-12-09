import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;

public class TwoCastle extends JPanel {

	//Fields
    private Castle castle1;
    private Castle castle2;

    public TwoCastle() {
        // Castle 1 (pink) position
        this.castle1 = new Castle(100, 80);
        this.castle1.setWallColor(new Color(255, 228, 225));
        this.castle1.setDoorColor(Color.YELLOW);

        // Castle 2 (dark grey) position
        this.castle2 = new Castle(); 
        this.castle2.setWallColor(Color.DARK_GRAY);
        this.castle2.setDoorColor(new Color(128, 0, 128)); //Purple
        this.castle2.setDoorHeight(100); 
    }

    @Override
    public void paintComponent(Graphics g) {
        
        super.paintComponent(g);   
        
        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 1050, 450); 

        // Grass
        g.setColor(new Color(34, 139, 34)); 
        g.fillRect(0, 280, 1050, 170); 

        // Moat
        g.setColor(Color.BLUE);
        g.fillRect(0, 320, 1050, 80); 
		
        // Waves
        g.setColor(new Color(65, 105, 225)); 
        for (int i = 0; i < 1050; i += 20) { 
            g.drawArc(i, 315, 20, 10, 0, -180);
        }
		
		// Clouds
		g.setColor(Color.WHITE);
        g.fillOval(50, 50, 50, 30);
        g.fillOval(70, 40, 50, 40);
        g.fillOval(90, 50, 50, 30);
        g.fillOval(350, 70, 60, 40);
        g.fillOval(380, 60, 60, 50);
        g.fillOval(700, 50, 70, 45);
        g.fillOval(740, 40, 70, 55);
        g.fillOval(770, 50, 70, 45);
             
        //Draw castles
        this.castle1.draw(g);
        this.castle2.draw(g);
    }

    public static void main(String[] args) {
        
        var window = new JFrame("My Amazing Castles");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);       
        var panel = new TwoCastle();               
        panel.setPreferredSize(new Dimension(1050, 450));        
        window.setContentPane(panel); 
        window.pack();
        window.setVisible(true);
    }
}
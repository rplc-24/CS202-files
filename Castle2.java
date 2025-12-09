import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;


public class Castle2 extends JPanel {

    
    int castleYOffset = -50;

    
    @Override
    public void paintComponent(Graphics g) {
       
        
        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 800, 400);

        // Grass
        g.setColor(new Color(34, 139, 34)); 
        g.fillRect(0, 280, 800, 150);

        // Moat
        g.setColor(Color.BLUE);
        g.fillRect(0, 320, 800, 80);
		
        // Add some simple waves to the moat
        g.setColor(new Color(65, 105, 225)); 
        for (int i = 0; i < 800; i += 20) {
            g.drawArc(i, 315, 20, 10, 0, -180);
        }
		
		
		g.setColor(Color.WHITE);
        // Cloud 1
        g.fillOval(50, 50, 50, 30);
        g.fillOval(70, 40, 50, 40);
        g.fillOval(90, 50, 50, 30);
        // Cloud 2
        g.fillOval(250, 80, 60, 40);
        g.fillOval(280, 70, 60, 50);
        // Cloud 3
        g.fillOval(450, 60, 70, 45);
        g.fillOval(490, 50, 70, 55);
        g.fillOval(520, 60, 70, 45);

        
 
        // Main castle body
        g.setColor(Color.GRAY);
        
        g.fillRect(150, 150 + castleYOffset, 300, 150);

        // Left Tower
        g.fillRect(100, 100 + castleYOffset, 75, 200);

        // Right Tower
        g.fillRect(425, 100 + castleYOffset, 75, 200);

        // Crenellations (the top parts of the towers)
        g.setColor(Color.DARK_GRAY);
        // Left tower crenellations
        g.fillRect(100, 100 + castleYOffset, 15, 15);
        g.fillRect(130, 100 + castleYOffset, 15, 15);
        g.fillRect(160, 100 + castleYOffset, 15, 15);
        // Right tower crenellations
        g.fillRect(425, 100 + castleYOffset, 15, 15);
        g.fillRect(455, 100 + castleYOffset, 15, 15);
        g.fillRect(485, 100 + castleYOffset, 15, 15);

        // Front Door 
        g.setColor(new Color(139, 69, 19)); 
        g.fillRect(275, 220 + castleYOffset, 50, 80);
        g.fillArc(275, 200 + castleYOffset, 50, 40, 0, 180);
     
        // Signpost
        g.setColor(new Color(92, 64, 51));
        g.fillRect(580, 245, 10, 70);

        // Signboard
        g.setColor(new Color(210, 180, 140));
        g.fillRect(530, 250, 110, 40);

        // Text on the sign
        g.setColor(Color.BLACK);      
        g.drawString("Riley's Castle", 550, 280);
    }

    public static void main(String[] args) {
        
        var window = new JFrame("My Amazing Castle");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(800, 400); 
        window.setContentPane(new Castle2());
        window.setVisible(true);
    }
}
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Polygon;

public class PH extends JPanel {

    
    private final Color ROYAL_BLUE = new Color(0, 56, 168);
    private final Color SCARLET_RED = new Color(206, 17, 38);
    private final Color GOLDEN_YELLOW = new Color(252, 209, 22);

    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int flagWidth = getWidth();
        int flagHeight = getHeight();

        
        int stripeHeight = flagHeight / 2;

        // 1. Draw the top blue stripe
        g.setColor(ROYAL_BLUE);
        g.fillRect(0, 0, flagWidth, stripeHeight);

        // 2. Draw the bottom red stripe
        g.setColor(SCARLET_RED);
        g.fillRect(0, stripeHeight, flagWidth, flagHeight - stripeHeight);

        // 3. Draw the white equilateral triangle on the left side      
        int triangleBase = flagHeight;
        double triangleHeight = triangleBase * Math.sqrt(3) / 2.0;

        Polygon whiteTriangle = new Polygon();
        whiteTriangle.addPoint(0, 0); 
        whiteTriangle.addPoint(0, flagHeight); 
        whiteTriangle.addPoint((int) triangleHeight, stripeHeight); 

        g.setColor(Color.WHITE);
        g.fillPolygon(whiteTriangle);

        // 4. Draw the sun and stars in golden yellow
        g.setColor(GOLDEN_YELLOW);

        
        int sunCenterX = (int) (triangleHeight / 3.0);
        int sunCenterY = stripeHeight;
        int sunDiameter = (int) (flagHeight / 5.0); 
        g.fillOval(sunCenterX - sunDiameter / 2, sunCenterY - sunDiameter / 2, sunDiameter, sunDiameter);

       
        int starDiameter = (int) (flagHeight / 12.0); 

        
        int topStarX = (int) (triangleHeight * 0.1);
        int topStarY = (int) (flagHeight * 0.15);
        g.fillOval(topStarX, topStarY, starDiameter, starDiameter);

        
        int bottomStarX = topStarX;
        int bottomStarY = (int) (flagHeight * 0.85 - starDiameter);
        g.fillOval(bottomStarX, bottomStarY, starDiameter, starDiameter);

        
        int rightStarX = (int) (triangleHeight * 0.8 - starDiameter);
        int rightStarY = stripeHeight - starDiameter / 2;
        g.fillOval(rightStarX, rightStarY, starDiameter, starDiameter);
    }

    
    public static void main(String[] args) {
        JFrame window = new JFrame("Philippine Flag");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        window.setSize(800, 400);
        window.setMinimumSize(new Dimension(200, 100));

        
        PH flagPanel = new PH();
        window.setContentPane(flagPanel);
        window.setVisible(true);
    }
}
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;

public class Castle {

    //Fields
    private Point pos;
    private Color doorColor;
    private Color wallColor;
    private int doorHeight;
    
    public Castle() {
        // 'this' calls the other constructor in this same class
        this(600, 80);
    }

    public Castle(int x, int y) {
        this.pos = new Point(x, y);               
        this.wallColor = Color.GRAY;
        this.doorColor = new Color(139, 69, 19);
        this.doorHeight = 80;
    }

    //Methods  
    public void setDoorColor(Color c) {
        this.doorColor = c;
    }
   
    public void setWallColor(Color c) {
        this.wallColor = c;
    }

    public void setDoorHeight(int height) {
        this.doorHeight = height;
    }

    public void draw(Graphics g) {
        
        int x = pos.x;
        int y = pos.y;
        
        // Main castle body
        g.setColor(this.wallColor);
        g.fillRect(x + 50, y + 50, 300, 150); 

        // Left Tower
        g.fillRect(x, y, 75, 200);

        // Right Tower
        g.fillRect(x + 325, y, 75, 200);

        // Crenellations
        g.setColor(this.wallColor.darker());
        // Left tower crenellations
        g.fillRect(x, y, 15, 15);
        g.fillRect(x + 30, y, 15, 15);
        g.fillRect(x + 60, y, 15, 15);
        // Right tower crenellations
        g.fillRect(x + 325, y, 15, 15);
        g.fillRect(x + 355, y, 15, 15);
        g.fillRect(x + 385, y, 15, 15);

        
        g.setColor(this.doorColor);

        // 1. Define the bottom of the castle body
        int castleBottomY = y + 200;

        // 2. Calculate the top of the door's rectangle based on its height
        int doorRectTopY = castleBottomY - this.doorHeight;

        // 3. Draw the door's rectangle
        g.fillRect(x + 175, doorRectTopY, 50, this.doorHeight);

        // 4. Calculate the arc's position
        int arcTopY = doorRectTopY - 20;
        
        // 5. Draw the arc
        g.fillArc(x + 175, arcTopY, 50, 40, 0, 180);
    }
}
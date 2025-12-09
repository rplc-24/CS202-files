import java.awt.Color;
import java.awt.Graphics;

public class Water extends Sprite {
    public Water(int x, int y) {
        super();
        this.image = null;
        setLocation(x, y);
    }

    // Override draw() to paint a blue rectangle instead of an image
    @Override
    public void draw(Graphics g) {
        if (absolutePosition != null) {
            g.setColor(Color.BLUE);
            // Draw a square that fills one tile size
            g.fillRect(absolutePosition.x, absolutePosition.y, 
                       Globals.TILE_SIZE, Globals.TILE_SIZE);
        }
    }
}
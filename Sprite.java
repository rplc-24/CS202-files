import java.awt.Point;
import java.awt.Graphics;
import javax.swing.ImageIcon;

public abstract class Sprite {
    // FIELDS
    protected Point absolutePosition; 
    protected Point relativePosition;
    protected ImageIcon image;       

    // CONSTRUCTOR
    public Sprite() {
        this.absolutePosition = new Point(0, 0); 
        this.relativePosition = new Point(0, 0);
        this.image = null;
    }

    // METHODS
    public Point getRelativePosition() {
        return relativePosition;
    }

    public void setLocation(int x, int y) {
        this.relativePosition.setLocation(x, y);
              
        int absX = x * Globals.TILE_SIZE + Globals.MAP_OFFSET_X;
        int absY = y * Globals.TILE_SIZE + Globals.MAP_OFFSET_Y;
        this.absolutePosition.setLocation(absX, absY);
    }

    public void setLocation(Point p) {
        if (p == null) {
            this.absolutePosition = null;
            this.relativePosition = null;
        } else {
            setLocation(p.x, p.y);
        }
    }

    public void draw(Graphics g) {
        if (absolutePosition != null && image != null) {
            image.paintIcon(null, g, absolutePosition.x, absolutePosition.y);
        }
    }
    
    
    // Override equals
    @Override
    public boolean equals(Object obj) {
        // Basic check: is the other object a Sprite?
        if (!(obj instanceof Sprite)) {
            return false;
        }
        Sprite other = (Sprite) obj;
        
        // If either position is null, they can't be equal in this game context
        if (this.relativePosition == null || other.relativePosition == null) {
            return false;
        }
        
        // Return true if x and y match
        return this.relativePosition.equals(other.relativePosition);
    }

    // Keep isNear for the robbers logic
    public boolean isNear(Sprite other) {
        if (this.relativePosition == null || other.relativePosition == null) {
            return false;
        }
        int dx = Math.abs(this.relativePosition.x - other.getRelativePosition().x);
        int dy = Math.abs(this.relativePosition.y - other.getRelativePosition().y);
        
        return dx <= 1 && dy <= 1;
    }
}
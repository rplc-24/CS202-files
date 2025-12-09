import javax.swing.*;
import java.awt.*;

// "Cannot be instantiated" means abstract
public abstract class Pokemon {
    
    // Private fields as requested
    private ImageIcon image;
    private Point location;
    private int id;

    // EXTRA CREDIT LOGIC:
    // A static variable is shared by ALL instances of Pokemon.
    // We use this to track which number to assign next.
    public static int nextId = 1; 

    public Pokemon() {
        // Random location between 0 and 800
        int x = (int)(Math.random() * 800);
        int y = (int)(Math.random() * 800);
        this.location = new Point(x, y);

        // Assign the current static counter to this instance's ID, then increment the counter
        this.id = nextId;
        nextId++;
    }

    public void setImage(String filename) {
        // Load the image based on the filename passed from the subclass
        this.image = new ImageIcon(filename);
    }

    public void draw(Graphics g) {
        // Render the image at the Point location
        if (image != null) {
            image.paintIcon(null, g, location.x, location.y);
        }
        
        // Draw the ID number next to or on top of the image
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(String.valueOf(this.id), location.x, location.y);
    }
    
    // Getter needed for the Main class to check which ID was typed
    public int getId() {
        return this.id;
    }
    
    // Helper to reset IDs when the game restarts
    public static void resetIdCounter() {
        nextId = 1;
    }
}
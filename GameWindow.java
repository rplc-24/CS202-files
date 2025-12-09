import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class GameWindow {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
                        
            int windowWidth = Globals.MAP_COLS * Globals.TILE_SIZE + 2 * Globals.MAP_OFFSET_X;
            int windowHeight = Globals.MAP_ROWS * Globals.TILE_SIZE + 2 * Globals.MAP_OFFSET_Y;
            
            JFrame frame = new JFrame("Final Project");
            Game gamePanel = new Game(); 
            
            frame.add(gamePanel);
            
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                   
            frame.setSize(windowWidth, windowHeight); 
            
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Graphics;
import java.awt.Color;


public class Flag extends JPanel {

    
    private int numStripes;
    private int numStarRows;
    private int numStarColumns;

    
    public Flag() {
        // Prompt user for input using JOptionPane
        try {
            String stripesInput = JOptionPane.showInputDialog(this, "Enter the number of stripes:", "Number of Stripes", JOptionPane.QUESTION_MESSAGE);
            numStripes = Integer.parseInt(stripesInput);

            String starRowsInput = JOptionPane.showInputDialog(this, "Enter the number of star rows:", "Number of Star Rows", JOptionPane.QUESTION_MESSAGE);
            numStarRows = Integer.parseInt(starRowsInput);

            String starColumnsInput = JOptionPane.showInputDialog(this, "Enter the number of star columns:", "Number of Star Columns", JOptionPane.QUESTION_MESSAGE);
            numStarColumns = Integer.parseInt(starColumnsInput);

        } catch (NumberFormatException e) {
            // Handle cases where user enters non-integer values or cancels input
            JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid integers. Using default values (13 stripes, 6 star rows, 8 star columns).", "Input Error", JOptionPane.ERROR_MESSAGE);
            numStripes = 13;
            numStarRows = 6;
            numStarColumns = 8;
        } catch (NullPointerException e) {
            // Handle cases where user closes the dialogs without input
             JOptionPane.showMessageDialog(this, "No input provided. Using default values (13 stripes, 6 star rows, 8 star columns).", "Input Cancelled", JOptionPane.WARNING_MESSAGE);
            numStripes = 13;
            numStarRows = 6;
            numStarColumns = 8;
        }

        // Ensure that dimensions are at least 1 to prevent division by zero or rendering issues
        if (numStripes <= 0) {
            numStripes = 1;
        }
        if (numStarRows <= 0) {
            numStarRows = 1;
        }
        if (numStarColumns <= 0) {
            numStarColumns = 1;
        }
    }

    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 

        // Get current width and height of the panel
        int flagWidth = getWidth();
        int flagHeight = getHeight();

        
        if (flagWidth <= 0 || flagHeight <= 0) {
            return;
        }

        
        double stripeHeight = (double) flagHeight / numStripes;       
        double blueBoxHeight = stripeHeight * 7;
        
        if (blueBoxHeight > flagHeight) {
            blueBoxHeight = flagHeight;
        }
        
        double blueBoxWidth = flagWidth * 2.0 / 5.0; 

        // 1. Draw stripes
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, flagWidth, flagHeight);

        for (int i = 0; i < numStripes; i++) {
            if (i % 2 == 0) { 
                g.setColor(Color.RED);               
                g.fillRect(0, (int) (i * stripeHeight), flagWidth, (int) (stripeHeight + 1));
            }
        }

        // 2. Draw the blue box (union) in the top-left corner
        g.setColor(Color.BLUE);
        g.fillRect(0, 0, (int) blueBoxWidth, (int) blueBoxHeight);

        // 3. Draw white stars (ovals) within the blue box
        g.setColor(Color.WHITE);

        
        double starMarginX = blueBoxWidth * 0.05;
        double starMarginY = blueBoxHeight * 0.05;
       
        double effectiveStarAreaWidth = blueBoxWidth - (2 * starMarginX);
        double effectiveStarAreaHeight = blueBoxHeight - (2 * starMarginY);

        // Prevent division by zero or negative dimensions if the blue box is too small
        if (effectiveStarAreaWidth <= 0 || effectiveStarAreaHeight <= 0) {
            return;
        }

        
        double starCellWidth = effectiveStarAreaWidth / numStarColumns;
        double starCellHeight = effectiveStarAreaHeight / numStarRows;
       
        double starOvalWidth = starCellWidth * 0.7;
        double starOvalHeight = starCellHeight * 0.7;

        
        for (int row = 0; row < numStarRows; row++) {
            for (int col = 0; col < numStarColumns; col++) {
                
                double centerX = starMarginX + (col * starCellWidth) + (starCellWidth / 2);
                double centerY = starMarginY + (row * starCellHeight) + (starCellHeight / 2);
                
                // This centers the oval within its calculated cell
                int starX = (int) (centerX - (starOvalWidth / 2));
                int starY = (int) (centerY - (starOvalHeight / 2));

                // Draw the white oval
                g.fillOval(starX, starY, (int) starOvalWidth, (int) starOvalHeight);
            }
        }
    }

    
    public static void main(String[] args) {
        JFrame window = new JFrame("U.S. Flag Generator");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(800, 500); // Set an initial window size
        window.setMinimumSize(new java.awt.Dimension(300, 200)); // Set a minimum size to prevent extreme scaling issues

        
        Flag flagPanel = new Flag();
        window.setContentPane(flagPanel); 
        window.setVisible(true); 
    }
}

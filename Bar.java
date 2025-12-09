import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Arrays;

public class Bar extends JPanel {
  
    private String[] joystickNames;
    private double[] averageScores;
    private double maxAverage = 0.0;
   
   //File reader
    public Bar() {
        String fileName = JOptionPane.showInputDialog("Please enter the data file name (e.g., data.csv):");

        if (fileName == null || fileName.trim().isEmpty()) {
            System.out.println("No file name entered. Exiting program.");
            return;
        }

        File dataFile = new File(fileName);
        int playerCount = 0;
        double[] totalScores = null;

		//Try-catch block
        try (Scanner fileScanner = new Scanner(dataFile)) {
            String[] rawHeaders;
            if (fileScanner.hasNextLine()) {
                rawHeaders = fileScanner.nextLine().split(",");
            } else {
                JOptionPane.showMessageDialog(null, "File is empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            int startColumn = 0;
            if (rawHeaders[0].toLowerCase().contains("player")) {
                joystickNames = new String[rawHeaders.length - 1];
                System.arraycopy(rawHeaders, 1, joystickNames, 0, rawHeaders.length - 1);
                startColumn = 1; // Data scores will also start from column 1
            } else {
                joystickNames = rawHeaders;
            }
           
			//Calculator of avg scores
            totalScores = new double[joystickNames.length];

            while (fileScanner.hasNextLine()) {
                String scoreLine = fileScanner.nextLine();
                if (scoreLine.trim().isEmpty()) {
                    continue;
                }
                String[] scores = scoreLine.split(",");
                
                // Check if there are enough columns for the joysticks.
                if (scores.length >= joystickNames.length + startColumn) { 
                    playerCount++;
                    for (int i = 0; i < joystickNames.length; i++) {
                        try {
                            
                            totalScores[i] += Double.parseDouble(scores[i + startColumn]); 
                        } catch (NumberFormatException e) {
                            System.err.println("Warning: Could not parse score. Skipping.");
                        }
                    }
                }
            }

            if (playerCount > 0) {
                averageScores = new double[joystickNames.length];
                for (int i = 0; i < totalScores.length; i++) {
                    averageScores[i] = totalScores[i] / playerCount;
                    if (averageScores[i] > maxAverage) {
                        maxAverage = averageScores[i];
                    }
                }
            }
            
            System.out.println("Data loaded successfully.");
            System.out.println("Number of players: " + playerCount);
            System.out.println("Averages: " + Arrays.toString(averageScores));
            System.out.println("Max Average: " + maxAverage);

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: Could not find file '" + fileName + "'", "File Not Found", JOptionPane.ERROR_MESSAGE);
            System.err.println("Could not open file: " + fileName);
        }
    }
  
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // If data failed to load, display an error message on the panel.
        if (averageScores == null || joystickNames == null || maxAverage == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString("No data to display.", 20, 40);
            return;
        }

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        
        // Define dimensions and spacing for the bars to center them vertically.
        int numBars = averageScores.length;
        int barHeight = 40;
        int spacing = 20;
        int totalChartHeight = (barHeight * numBars) + (spacing * (numBars - 1));
        int yStart = (panelHeight - totalChartHeight) / 2;

        // Loop through each joystick's data to draw its corresponding bar and label.       
		for (int i = 0; i < averageScores.length; i++) {
			int barWidth = (int) ((averageScores[i] / maxAverage) * (panelWidth - 40)); 
			int y = yStart + i * (barHeight + spacing);

			
			Color barColor;
			if (i % 3 == 0) {
			barColor = new Color(70, 130, 180);
			} else if (i % 3 == 1) {
			barColor = new Color(255, 165, 0); 
			} else {
			barColor = new Color(60, 179, 113);
			}

			// Draw the bar using the color we chose
			g.setColor(barColor);
			g.fillRect(20, y, barWidth, barHeight);
			
    
			// Check if the bar color is dark or light to pick a contrasting text color
			double luminance = (0.299 * barColor.getRed() + 0.587 * barColor.getGreen() + 0.114 * barColor.getBlue());
			if (luminance > 128) {
			g.setColor(Color.BLACK); 
			} else {
			g.setColor(Color.WHITE); 
			}
    
			g.setFont(new Font("SansSerif", Font.BOLD, 14));
			String label = String.format("%s (Avg: %.2f)", joystickNames[i], averageScores[i]);
    			
			g.drawString(label, 25, y + barHeight / 2 + 5);
		}
    }
   
    public static void main(String[] args) {
       
        JFrame window = new JFrame("Joystick Performance Results");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(800, 600);       
        window.setContentPane(new Bar());       
        window.setVisible(true);
    }
}
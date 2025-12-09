import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font; 


public class Ticket extends JPanel {
	
	
	int age;
	String messageToDisplay;
	ImageIcon imageToDisplay;
	
	
	public Ticket() {
		//User Input and Logic
		int discountChoice = JOptionPane.showConfirmDialog(
			null,
			"Do you have a student or military ID?",
			"Discount Check",
			JOptionPane.YES_NO_OPTION);
			
		// Prompt the user for their age using a different pop-up box.
		String ageString = JOptionPane.showInputDialog("Please enter your age:");
		
		
		age = Integer.parseInt(ageString);
		
		
		//Show what happens for invalid ages like -5 or 130.
		if (age < 0 || age >= 120) {
			messageToDisplay = "Are you sure you typed that correctly?";
			imageToDisplay = null; // No image for invalid input
		} 
		
		//Show an age like 2 (Free, Transformers image).
		else if (age >= 0 && age < 3) {
			messageToDisplay = "You get in free!";
			imageToDisplay = new ImageIcon("transformers.png");
		} 
		
		//Show an age like 8 ($7.00, John Wick image).
		else if (age >= 3 && age <= 11) {
			messageToDisplay = "You owe $7.00!";
			imageToDisplay = new ImageIcon("wick.png");
		} 
		
		//Show an age like 30 with NO discount ($10.00, F&F image).
		else if (age > 11 && age < 60) {
			
			//Correct price for military and students.			 
			if (discountChoice == JOptionPane.YES_OPTION) {
				messageToDisplay = "With your discount, you owe $8.00!";
			} else {
				messageToDisplay = "You owe $10.00!";
			}
			imageToDisplay = new ImageIcon("f&f.png");
		} 
		
		//Show an age like 75 ($7.00, old movie image).
		else {
			messageToDisplay = "That will be $7.00, please.";
			imageToDisplay = new ImageIcon("oldmovie.png");
		}
	}

	
	@Override
	public void paintComponent(Graphics g) {
	
		
		//Set a dark background color
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 600, 600);
		
		//Set the color and a larger font for our message text
		g.setColor(Color.WHITE);
		g.setFont(new Font("Arial", Font.BOLD, 24));
		
		//Draw the message that we determined in the constructor.
		g.drawString(messageToDisplay, 50, 50);
		
		// We only try to draw the image if it's not null. This prevents
		// an error when the user enters an invalid age.
		if (imageToDisplay != null) {
			imageToDisplay.paintIcon(this, g, 50, 80);
		}
	}

	
	public static void main(String[] args) {
		
		JFrame window = new JFrame("Laie Palms Cinemas");
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		window.setSize(600, 600);
		
		window.setContentPane(new Ticket());
		
		window.setVisible(true);
	}
}
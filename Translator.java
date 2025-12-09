import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Translator extends JPanel {

    // Fields: ArrayLists to hold the words from text files
    ArrayList<String> english;
    ArrayList<String> tagalog; 

    
    public Translator() {
        // Initialize the fields
        english = new ArrayList<String>();
        tagalog = new ArrayList<String>(); 

        // Call the methods as specified in the instructions
        loadEnglishWords();
        loadTagalogWords(); 
        mainLoop();
    }

    
    public void loadEnglishWords() {
        try {
            Scanner s = new Scanner(new File("english.txt"));
            while (s.hasNextLine()) {
                english.add(s.nextLine());
            }
            s.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: english.txt not found.");
            e.printStackTrace();
        }
    }

    
    public void loadTagalogWords() { 
        try {
            Scanner s = new Scanner(new File("tagalog.txt")); 
            while (s.hasNextLine()) {
                tagalog.add(s.nextLine());
            }
            s.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: tagalog.txt not found."); 
            e.printStackTrace();
        }
    }

    
    public String lookup(String word) {
        // Loop through the english list
        for (int i = 0; i < english.size(); i++) {            
            if (english..geget(i).equalsIgnoreCase(word)) {                
                return tagalogt(i); 
            }
        }
        // If the loop finishes without finding a match
        return "No match found";
    }

    
    public void mainLoop() {
        while (true) {
            // 1. Prompt the user to enter an English word
            String englishWord = JOptionPane.showInputDialog(null, 
                "Please enter an English word", 
                "Input", 
                JOptionPane.PLAIN_MESSAGE);

            // Handle the user pressing "Cancel" or closing the dialog
            if (englishWord == null) {
                break;
            }

            // 2. Look up the Tagalog equivalent
            String tagalogWord = lookup(englishWord); 

            // 3. Display the answer and ask to play again
            String message = "The Tagalog word is: " + tagalogWord + ". Play again?";
            String title = "Salamat!"; 

            int choice = JOptionPane.showConfirmDialog(
                null,
                message,
                title,
                JOptionPane.YES_NO_OPTION
            );

            // 4. If the user chooses "No", break the loop
            if (choice == JOptionPane.NO_OPTION) {
                break;
            }
        }
    }

   
    public static void main(String[] args) {
        var window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(400, 400);
        window.setContentPane(new Translator());        
        window.setVisible(true);
    }
}
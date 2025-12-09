import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class PokemonGame extends JPanel implements KeyListener {

    // The data structure for polymorphism
    private ArrayList<Pokemon> pokeList;

    public PokemonGame() {
        // Initialize the list
        pokeList = new ArrayList<>();
        
        // Setup the window
        JFrame frame = new JFrame("Pokemon Final Exam Part 2");
        frame.setSize(1000, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Add this panel to the frame
        frame.add(this);
        
        // Add key listener to handle input
        frame.addKeyListener(this);
        
        // Spawn the initial batch
        spawnPokemon();
        
        frame.setVisible(true);
    }

    private void spawnPokemon() {
        // Reset the static ID counter in the Pokemon class so IDs start at 1 again
        Pokemon.resetIdCounter();
        
        // Instantiate exactly 9 pokemon
        for (int i = 0; i < 9; i++) {
            // Randomly choose a type (0-5)
            int randomType = (int)(Math.random() * 6);
            
            Pokemon p = null;
            
            // Polymorphism in action: assigning subclasses to the base class variable
            if (randomType == 0) p = new Pichu();
            else if (randomType == 1) p = new Pikachu();
            else if (randomType == 2) p = new Raichu();
            else if (randomType == 3) p = new Charmander();
            else if (randomType == 4) p = new Charmeleon();
            else if (randomType == 5) p = new Charizard();
            
            pokeList.add(p);
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Loop through the ArrayList and draw each one
        for (Pokemon p : pokeList) {
            p.draw(g);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Get the character typed
        char c = e.getKeyChar();
        
        // Attempt to convert char to int (e.g., '1' -> 1)
        // Character.getNumericValue works well here
        int idToRemove = Character.getNumericValue(c);

        // We need to remove the pokemon with this ID.
        // We use removeIf (Java 8+) for clean code, or a standard loop.
        // Using a standard loop requires care to avoid ConcurrentModificationException,
        // so we break after removing one.
        for (int i = 0; i < pokeList.size(); i++) {
            if (pokeList.get(i).getId() == idToRemove) {
                pokeList.remove(i);
                break; // Stop looking after finding the match
            }
        }

        // Check reset condition: if list is empty, spawn new ones
        if (pokeList.isEmpty()) {
            spawnPokemon();
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) { } // Not needed

    @Override
    public void keyReleased(KeyEvent e) { } // Not needed

    public static void main(String[] args) {
        new PokemonGame();
    }
}
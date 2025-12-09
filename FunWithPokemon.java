import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class FunWithPokemon extends JPanel implements MouseListener {

    private Charmander john;
    private Pichu riley;
    private Bulbasaur matt;
    private Cubone momoka;

    public FunWithPokemon() {
        john = new Charmander("John's Charmander");
        john.moveTo(50, 100);
        riley = new Pichu("Riley's Pichu");
        riley.moveTo(300, 300);
        riley.printFunFacts();
        Pokemon winner = riley.battleWith(john);
        System.out.println("The winner is " + winner.getName());
        matt = new Bulbasaur("Matt's bulbasaur");
        matt.moveTo(50, 400);
        momoka = new Cubone("Momoka's pet cubone");
        momoka.moveTo(300, 50);
        addMouseListener(this);
    }

    @Override
    public void paintComponent(Graphics g) {
        john.draw(g);
        riley.draw(g);
        matt.draw(g);
        momoka.draw(g);
    }

    public static void main(String[] args) {
        var window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600,600);
        window.setContentPane(new FunWithPokemon());
        window.setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        if (riley.contains(x,y)) {
            System.out.println("You tapped the pichu!!!!");
        }
        if (john.contains(x,y)) {
            System.out.println("You tapped the charmander!!!!");
        }
        if (momoka.contains(x,y)) {
            System.out.println("You tapped the cubone!!!!");
        }
        if (matt.contains(x,y)) {
            System.out.println("You tapped the bulbasaur!!!!");
        }

        //System.out.println("Mouse pressed at " + x + "," + y);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        //System.out.println("Mouse released at " + x + "," + y);
    }

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
}
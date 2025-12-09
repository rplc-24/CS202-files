import javax.swing.ImageIcon;

public class Robber extends Sprite {
    public Robber(int x, int y) {
        super();
        this.image = new ImageIcon("robber.png");
        setLocation(x, y);
    }
}
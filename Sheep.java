import javax.swing.ImageIcon;

public class Sheep extends Sprite {
    public Sheep(int x, int y) {
        super();
        this.image = new ImageIcon("sheep.png");
        setLocation(x, y);
    }
}
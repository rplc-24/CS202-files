import javax.swing.*;
import java.awt.*;

public class AsteroidB612 extends JPanel {

	ImageIcon sheepImg;
	LittlePrince momoka;
	LittlePrince song;
	LittlePrince tui;
	
	public AsteroidB612() {		
		sheepImg = new ImageIcon("sheep.png");
		momoka = new LittlePrince();
		momoka.setBowtieColor(Color.Magenta);
		momoka.moveBy(-50, 0);
		song = new LittlePrince(100, -80);
		tui = new LittlePrince(0, 200, Color.MAGENTA);
	}

	@Override
	public void paintComponent(Graphics g) {
		//dy = 50;
		Point[] stars = new Point[5];
		stars[0] = new Point(50, 50);
		stars[1] = new Point(60, 100);
		stars[2] = new Point(300, 150);
		stars[3] = new Point(350, 30);
		stars[4] = new Point(250, 200);
		
		int w = getWidth();
		int h = getHeight();
		
		// draw the inky blackness of outer space
		g.setColor(Color.BLACK);
		g.fillRect(0,0,w,h);
		
		g.setColor(Color.WHITE);
		for (var star : stars) {
			g.fillOval(star.x, star.y, 5, 5);
		}
		
		//draw the gray asteroid
		g.setColor(Color.GRAY);
		g.fillOval(-200, 200, 800, 800);
		
		momoka.draw(g);
		song.draw(g);
		tui.draw(g);
	}
	

	public static void main(String[] args) {
		var window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setSize(400,400);
		window.setContentPane(new AsteroidB612());
		window.setVisible(true);
	}
}

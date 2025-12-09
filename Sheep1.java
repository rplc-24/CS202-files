import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Point;
	public class AsteroidB612 extends JPanel {
int dy;
//String hasSheep;
boolean hasSheep;
ImageIcon sheepImg;
public AsteroidB612() {
int[] tui = {4,9,1,5,2};
System.out.println("The first value in Tui's array is " + tui[0]);
tui[3]++;
System.out.println("The 4th value in Tui's array is + " + tui[3]);
String[] row1;
row1 = new String[8];
row1[0] = "Song";
row1[1] = "Zack";
row1[2] = "Jacob";
row1[3] = "Kent";
row1[4] = "Balaji";
row1[5] = "Romel";
row1[6] = "Reilan";
row1[7] = "Nahau";
//row1[8] = "Ivy";
for (var student : row1) {
System.out.println(student + "'s favorite class is CS202");
}
String friends = "Eric,Will,Momoka,John,Riley,Matt,Isaiah,Ivy";
String[] row2 = friends.split(",");
for (var student : row2) {
System.out.println(student + "'s favorite class is CS202");
}
//Your custom initialization code here
//String hewlett = JOptionPane.showInputDialog("Please enter a DY value
for the prince");
dy = 0;//Integer.parseInt(hewlett);
//hasSheep = JOptionPane.showInputDialog("Does the prince get a sheep?
(Y/N)");
/*int song = JOptionPane.showConfirmDialog(null,
"Does the prince get a sheep?",
"CS202", JOptionPane.YES_NO_OPTION);
if (song == JOptionPane.YES_OPTION) {
hasSheep = true;
} else {
hasSheep = false;
}*/
hasSheep = false;
sheepImg = new ImageIcon("sheep.png");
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
//draw the little prince's head
g.setColor(new Color(184,159,124));
g.fillOval(175,50+dy,50,50);
//draw the little prince's body
g.setColor(Color.GREEN);
g.fillRect(175,100+dy,50,80); //shirt
g.fillRect(175,180+dy,20,60); //left leg
g.fillRect(205,180+dy,20,60); //right leg
//draw the bow tie
g.setColor(Color.RED);
g.fillOval(191, 92+dy, 10,15);
g.fillOval(199, 92+dy, 10,15);
/*if (hasSheep.equals("y") || hasSheep.equals("Y")) {
sheepImg.paintIcon(null, g, 50, 200+dy);
}*/
/*if (hasSheep.equalsIgnoreCase("Y")) {
sheepImg.paintIcon(null, g, 50, 200+dy);
}*/
if (hasSheep == true) {
sheepImg.paintIcon(null, g, 50, 200+dy);
}
g.setColor(Color.WHITE);
if (dy < 0) {
g.drawString("Negative DY! The prince will float!", 20 ,20);
} else if (dy > 0) {
g.drawString("Positive DY! The prince will stay on the
asteroid.", 20 ,20);
} else {
g.drawString("Zero DY! He'll stay near the center of the
screen.", 20 ,20);
}
}
public static void main(String[] args) {
var window = new JFrame();
window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
window.setSize(400,400);
window.setContentPane(new AsteroidB612());
window.setVisible(true);
}
}
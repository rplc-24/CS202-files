import javax.swing.JPanel;
import javax.swing.JOptionPane; 
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.util.ArrayList;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class Game extends JPanel implements KeyListener {
    // FIELDS
    private Ammon ammon;
    private ArrayList<Sheep> sheepList;
    private ArrayList<Water> waterList;
    private ArrayList<Robber> robberList;
    private ArrayList<Tree> treeList;
    private ArrayList<Sprite> allSprites;   
    private int sheepCount;
    private int robberCount; 
    
    // CONSTRUCTOR    
    public Game() {    
        sheepList = new ArrayList<>();
        waterList = new ArrayList<>();
        robberList = new ArrayList<>();
        treeList = new ArrayList<>();
        allSprites = new ArrayList<>();
        
        reset();
        
        addKeyListener(this);
        setFocusable(true); 
        requestFocusInWindow(); 
    }
       
    private void reset() {
        sheepList.clear();
        waterList.clear();
        robberList.clear();
        treeList.clear();
        allSprites.clear();
        
        // 1. Ammon (Top Center)
        ammon = new Ammon(5, 0); 
        allSprites.add(ammon);

        // 2. Trees (Corners)
        addSprite(new Tree(0, 0), treeList);
        addSprite(new Tree(1, 0), treeList);
        addSprite(new Tree(8, 0), treeList);
        addSprite(new Tree(9, 0), treeList);
        addSprite(new Tree(0, 9), treeList);
        addSprite(new Tree(9, 9), treeList);

        // 3. Water (Central Cross Shape)
        for (int x = 2; x <= 7; x++) {
            for (int y = 3; y <= 6; y++) {
                addSprite(new Water(x, y), waterList);
            }
        }
        addSprite(new Water(3, 2), waterList);
        addSprite(new Water(4, 2), waterList);
        addSprite(new Water(5, 2), waterList);
        addSprite(new Water(6, 2), waterList);
        addSprite(new Water(3, 7), waterList);
        addSprite(new Water(4, 7), waterList);
        addSprite(new Water(5, 7), waterList);
        addSprite(new Water(6, 7), waterList);

        // 4. Sheep (Around the water)
        addSprite(new Sheep(2, 2), sheepList);
        addSprite(new Sheep(7, 2), sheepList);
        addSprite(new Sheep(1, 3), sheepList);
        addSprite(new Sheep(1, 6), sheepList);
        addSprite(new Sheep(8, 3), sheepList);
        addSprite(new Sheep(8, 6), sheepList);
        addSprite(new Sheep(2, 7), sheepList);
        addSprite(new Sheep(7, 7), sheepList);

        // 5. Robbers (Bottom Row)
        for (int x = 1; x <= 8; x += 2) {
            addSprite(new Robber(x, 9), robberList);
        }
        
       
        sheepCount = sheepList.size();
        robberCount = robberList.size();
        
        repaint();
    }
    
    private <T extends Sprite> void addSprite(T sprite, ArrayList<T> specificList) {
        specificList.add(sprite);
        allSprites.add(sprite);
    }
    
    private void gameOver(String message) {
        int choice = JOptionPane.showConfirmDialog(
            this, 
            message + "\nDo you want to play again?", 
            "Game Over", 
            JOptionPane.YES_NO_OPTION
        );
        
        if (choice == JOptionPane.YES_OPTION) {
            reset(); 
        } else {
            System.exit(0); 
        }
    }
    
    private boolean hitATree(Point p) {
        for (Tree tree : treeList) {
            if (tree.getRelativePosition().equals(p)) {
                return true; 
            }
        }
        return false; 
    }

    //The Shoot Method
    private void shoot(String direction) {
        int dx = 0;
        int dy = 0;

        if (direction.equals("NORTH")) dy = -1;
        else if (direction.equals("SOUTH")) dy = 1;
        else if (direction.equals("WEST")) dx = -1;
        else if (direction.equals("EAST")) dx = 1;

        int checkX = ammon.getRelativePosition().x + dx;
        int checkY = ammon.getRelativePosition().y + dy;

        while (checkX >= 0 && checkX < Globals.MAP_COLS && 
               checkY >= 0 && checkY < Globals.MAP_ROWS) {
            
            Point currentCheck = new Point(checkX, checkY);

            for (Tree t : treeList) {
                if (t.getRelativePosition().equals(currentCheck)) {
                    return; 
                }
            }

            for (Sheep s : sheepList) {
                if (s.getRelativePosition() != null && s.getRelativePosition().equals(currentCheck)) {
                    gameOver("Oh no! You shot a sheep! Shame on you.");
                    return;
                }
            }

            for (Robber r : robberList) {
                if (r.getRelativePosition() != null && r.getRelativePosition().equals(currentCheck)) {
                    r.setLocation(null); 
                    robberCount--;       
                    repaint();
                    return; 
                }
            }

            checkX += dx;
            checkY += dy;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // EXTRA CREDIT: Using SWITCH/CASE for Shooting controls
        switch (key) {
            case KeyEvent.VK_W:
                shoot("NORTH");
                return;
            case KeyEvent.VK_S:
                shoot("SOUTH");
                return;
            case KeyEvent.VK_A:
                shoot("WEST");
                return;
            case KeyEvent.VK_D:
                shoot("EAST");
                return;           
        }

        // Handle Movement (Arrow Keys)
        Point currentPos = ammon.getRelativePosition();
        Point nextPos = new Point(currentPos.x, currentPos.y);
        
        if (key == KeyEvent.VK_UP) nextPos.y--;
        else if (key == KeyEvent.VK_DOWN) nextPos.y++;
        else if (key == KeyEvent.VK_LEFT) nextPos.x--;
        else if (key == KeyEvent.VK_RIGHT) nextPos.x++;
        else return; 

        if (nextPos.x < 0 || nextPos.x >= Globals.MAP_COLS ||
            nextPos.y < 0 || nextPos.y >= Globals.MAP_ROWS) {
            return; 
        }

        if (hitATree(nextPos)) {
            return; 
        }

        ammon.setLocation(nextPos);
        
        
        // 1. Check Sheep (Rescue)
        for (Sheep sheep : sheepList) {
            if (sheep.getRelativePosition() != null && ammon.equals(sheep)) {
                sheep.setLocation(null); 
                sheepCount--;
                
                if (sheepCount == 0) {
                    repaint(); 
                    gameOver("Congratulations! You rescued all the sheep!");
                    return; 
                }
            }
        }
        
        // 2. Check Water (Death)
        for (Water water : waterList) {
            if (ammon.equals(water)) {
                repaint();
                gameOver("You fell in the water!");
                return;
            }
        }
        
        // 3. Check Robbers (Death by proximity)
        for (Robber robber : robberList) {
            if (robber.getRelativePosition() != null && ammon.isNear(robber)) {
                repaint();
                gameOver("You got too close to a robber!");
                return;
            }
        }

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        requestFocusInWindow(); 
        
        int mapWidth = Globals.MAP_COLS * Globals.TILE_SIZE;
        int mapHeight = Globals.MAP_ROWS * Globals.TILE_SIZE;
        int mapStartX = Globals.MAP_OFFSET_X;
        int mapStartY = Globals.MAP_OFFSET_Y;
        
        g.setColor(new Color(240, 240, 240)); 
        g.fillRect(0, 0, this.getWidth(), this.getHeight());
        
        g.setColor(new Color(200, 255, 200)); 
        g.fillRect(mapStartX, mapStartY, mapWidth, mapHeight);
        
        g.setColor(Color.BLACK);
        g.drawRect(mapStartX, mapStartY, mapWidth, mapHeight);
        
        for (Sprite s : allSprites) {
            s.draw(g);
        }

        // PART 1: Display Status Message
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        
        int textY = mapStartY + mapHeight + 30; 
        g.drawString("Sheep Remaining: " + sheepCount + "     Robbers Remaining: " + robberCount, mapStartX, textY);
    }
}
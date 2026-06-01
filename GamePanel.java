import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {
    private Thread gameThread;
    private final int FPS = 60;
    
    private KeyHandler keyH = new KeyHandler();
    private Player player = new Player(600, 100,1);
    private Player player2 = new Player(700, 100,2);
    private ArrayList<Platform> platforms = new ArrayList<>();

    public GamePanel() {
        this.setPreferredSize(new Dimension(1280, 720));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

        // Define our competitive stage layout
        platforms.add(new Platform(340, 500, 600, 20));  // Main stage
        platforms.add(new Platform(400, 380, 150, 10));  // Left floating platform
        platforms.add(new Platform(730, 380, 150, 10));  // Right floating platform
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                updatePhysics();
                repaint(); 
                delta--;
            }
        }
    }

    private void updatePhysics() {
        player.update(keyH, platforms);
        player2.update(keyH, platforms);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw all platforms
        for (Platform plat : platforms) {
            plat.draw(g);
        }
        
        // Draw player
        player.draw(g);
        player2.draw(g);
        
        g.dispose();
    }
}
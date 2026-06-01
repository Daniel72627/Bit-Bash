import java.awt.Graphics;
import java.awt.Color;
import java.util.ArrayList;

public class Player {
    public int x, y;
    public int width, height;
    public int PlayerNumber;
    
    public double xVelocity;
    public double yVelocity;
    
    private final double ACCELERATION = 0.8;
    private final double MAX_SPEED = 6.0;
    private final double FRICTION = 0.85;
    private final double GRAVITY = 0.6;
    
    private boolean isGrounded = false;

    public Player(int startX, int startY, int PlayerNumber) {
        this.x = startX;
        this.y = startY;
        this.width = 50;
        this.height = 50;
        this.xVelocity = 0;
        this.yVelocity = 0;
        this.PlayerNumber = PlayerNumber;
    }

    public void update(KeyHandler keyH, ArrayList<Platform> platforms) {
        
        if(PlayerNumber == 1) {

            if (keyH.leftPressed) xVelocity -= ACCELERATION;
            if (keyH.rightPressed) xVelocity += ACCELERATION;

            if (xVelocity > MAX_SPEED) xVelocity = MAX_SPEED;
            if (xVelocity < -MAX_SPEED) xVelocity = -MAX_SPEED;

            if (!keyH.leftPressed && !keyH.rightPressed) {
                xVelocity *= FRICTION;
                if (Math.abs(xVelocity) < 0.1) xVelocity = 0;
            }

            if (keyH.upPressed && isGrounded) {
                yVelocity = -14;
                isGrounded = false;
            }

        } else if (PlayerNumber == 2) {

            if (keyH.left2Pressed) xVelocity -= ACCELERATION;
            if (keyH.right2Pressed) xVelocity += ACCELERATION;

            if (xVelocity > MAX_SPEED) xVelocity = MAX_SPEED;
            if (xVelocity < -MAX_SPEED) xVelocity = -MAX_SPEED;

            if (!keyH.left2Pressed && !keyH.right2Pressed) {
                xVelocity *= FRICTION;
                if (Math.abs(xVelocity) < 0.1) xVelocity = 0;
            }

            if (keyH.up2Pressed && isGrounded) {
                yVelocity = -14;
                isGrounded = false;
            }

        }



        // Apply gravity
        yVelocity += GRAVITY;
        isGrounded = false;

        // Predict next positions
        x += (int) xVelocity;
        y += (int) yVelocity;

        // Collision detection with platforms
        for (Platform plat : platforms) {
            // Check horizontal overlap and if player is falling down into the platform
            if (x + width > plat.x && x < plat.x + plat.width) {
                // Check if player's feet hit the top surface of the platform
                if (y + height >= plat.y && y + height - yVelocity <= plat.y) {
                    y = plat.y - height;
                    yVelocity = 0;
                    isGrounded = true;
                }
            }
        }

   


        // Blast zone check (Reset if you fall off the stage entirely)
        if (y > 800) {
            x = 600;
            y = 100;
            xVelocity = 0;
            yVelocity = 0;
        }
    }

    public void draw(Graphics g) {
        if(PlayerNumber == 1) {
            g.setColor(Color.RED);
        } else if(PlayerNumber == 2) {
            g.setColor(Color.BLUE);
        }
        g.fillRect(x, y, width, height);
    }
}
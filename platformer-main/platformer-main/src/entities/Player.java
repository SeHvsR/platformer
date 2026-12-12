package entities;

import core.Input;

import java.awt.Color;
import java.awt.Graphics2D;
import level.Level;
public class Player extends Entity {

    private static final double MOVE_SPEED = 4.0;
    private static final double JUMP_SPEED = 12.0;
    private int lives = 3;
    private int invulnerable = 0;
    private final double startX, startY;

    public Player(double x, double y){
        super(x, y, 32, 48);
        startX = x;
        startY = y;
    }

    public void update(Input input, Level level){
        if (invulnerable > 0){
            invulnerable -= 1;
        }
        vx = 0;
        if (input.left) {
            vx -= MOVE_SPEED;
        }
         if (input.right) {
            vx += MOVE_SPEED;
        }

        if (input.jump && onGround) {
            vy = -JUMP_SPEED;
        }

        vy += GRAVITY;
        if (vy > MAX_FALL){
            vy = MAX_FALL;
        }
        
        moveAndCollide(level);
    }

    @Override 
    public void draw(Graphics2D g) {
        if (invulnerable > 0 || (invulnerable / 5 )%2 ==0){
            return;
        }
        g.setColor(Color.BLUE);
        g.fillRect((int)x, (int)y, width, height);

    }

    public int getLives(){
        return lives;
    }
    public boolean isInvulnerable(){
        return invulnerable > 0;
    }
    public void bounce (){
        vy = -8;
    }

    public void hit(){
        lives--;
        invulnerable = 90;
        x = startX;
        y = startY;
        vx = 0;
        vy = y;
    }
}

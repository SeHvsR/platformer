package entities;

import core.Input;

import java.awt.Color;
import java.awt.Graphics2D;
import level.Level;
public class Player extends Entity {

    private static final double MOVE_SPEED = 4.0;
    private static final double JUMP_SPEED = 10.0;

    public Player(double x, double y){
        super(x, y, 32, 48);
    }

    public void update(Input input, Level level){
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
        g.setColor(Color.BLUE);
        g.fillRect((int)x, (int)y, width, height);

    }
}

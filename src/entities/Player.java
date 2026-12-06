package entities;

import core.Input;

import java.awt.Color;
import java.awt.Graphics2D;

public class Player extends Entity {

    public Player(double x, double y){
        super(x, y, 32, 48);
    }

    public void update(Input input){
        vx = 0;
        if (input.left) {
            vx -= 4;
        }
         if (input.right) {
            vx += 4;
        }
        x += vx;
    }

    @Override 
    public void draw(Graphics2D g) {
        g.setColor(Color.BLUE);
        g.fillRect((int)x, (int)y, width, height);

    }
}

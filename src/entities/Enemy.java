package entities;

import level.Level;

import java.awt.Color;
import java.awt.Graphics2D;

public class Enemy extends Entity{

    public Enemy(double x, double y){
        super(x, y, 32, 32);
        vx -=1;
    }

    public void update(Level level){
        applyGravity();
        moveAndCollide(level);
        if (hitWall){
            vx -= vx;
        }
        if (onGround){
            int aheadCol = (int) Math.floor((vx > 0 ? x + width + 1 : x - 1) / Level.TILE);
            int feetRow = (int) Math.floor((y + height + 1) / Level.TILE);
            if (!level.isSolid(aheadCol, feetRow)){
                vx = -vx;
            }
        }
    }
    @Override
    public void draw(Graphics2D g){
        g.setColor(Color.RED);
        g.fillRect((int) x, (int) y, width, height);
    }
}

package entities;

import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class Entity {
    protected double x, y;
    protected double vx, vy;
    protected int width, height;
    protected static final double GRAVITY = 0.6;
    protected static final double MAX_FALL = 15;
    protected boolean onGround;

    public Entity(double x, double y, int width, int height){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Rectangle getBounds(){
      return new Rectangle((int)x, (int)y, width, height);  
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

    public abstract void draw(Graphics2D g);
}

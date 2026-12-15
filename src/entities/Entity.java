package entities;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import level.Level;

public abstract class Entity {
    protected double x, y;
    protected double vx, vy;
    protected int width, height;
    protected static final double GRAVITY = 0.6;
    protected static final double MAX_FALL = 15;
    protected boolean onGround;
    protected boolean hitWall;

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

    protected void moveAndCollide(Level level){
        hitWall = false;
        x += vx;
        int left = (int) Math.floor(x / Level.TILE);
        int right = (int) Math.ceil((x + width) / Level.TILE) - 1;
        int top = (int) Math.floor(y / Level.TILE);
        int botton = (int) Math.ceil((y + height) / Level.TILE) - 1;

        for (int r = top; r <= botton; r++){
            for(int c = left; c <= right; c++){
                if(level.isSolid(c, r)){
                    if( vx > 0){
                        x = c * Level.TILE - width;
                    }
                    if( vx < 0){
                        x = (c+1) * Level.TILE;
                    }
                    hitWall = true;
                }
            }
        }
        onGround = false;

        y += vy;
        left = (int) Math.floor(x / Level.TILE);
        right = (int) Math.ceil((x + width) / Level.TILE) - 1;
        top = (int) Math.floor(y / Level.TILE);
        botton = (int) Math.ceil((y + height) / Level.TILE) - 1;
        
        for(int r = top; r <= botton; r++){
            for(int c = left; c <= right; c++){
                if(level.isSolid(c, r)){
                    if( vy > 0){
                        y = r * Level.TILE - height;
                        vy = 0;
                        onGround = true;
                    }
                    if (vy < 0){
                        y = (r+1) * Level.TILE;
                        vy = 0;
                    }
                }
                }
            }
        }

        protected void applyGravity(){
            vy += GRAVITY;
            if (vy > MAX_FALL){
                vy = MAX_FALL;
            }
        }

        public double getVy() { return vy; }
    }
package entities;

import java.awt.Color;
import java.awt.Graphics2D;

public class Coin extends Entity{

    public Coin(double x, double y){
        super(x, y, 16, 16);
    }    
    @Override
    public void draw(Graphics2D g){
        g.setColor(Color.YELLOW);
        g.fillOval((int) x, (int) y, width, height);
    }
}

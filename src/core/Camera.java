package core;

import entities.Entity;

public class Camera {
    private double x;

    public double getX() {
        return x;
    }

    public void follow(Entity target, int levelWidthPx, int screenWidth){
        x = target.getBounds().getCenterX() - screenWidth/2.0;

        x = Math.max(0, Math.min(x, levelWidthPx - screenWidth));
    }

    
}

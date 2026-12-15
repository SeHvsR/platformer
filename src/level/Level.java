package level;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import entities.Coin;
import entities.Enemy;
import entities.*;

public class Level {
    public static final int TILE = 32;

    private final char[][] tiles;
    private final int cols;
    private final int rows;
    private double startX;
    private double startY;
    private final List<Enemy> enemies = new ArrayList<>();

    public Level(char[][] tiles){
        this.tiles = tiles;
        this.rows = tiles.length;
        this.cols = tiles[0].length;
    }

    public boolean isSolid(int col, int row){
        if (col < 0 || col >= cols){
            return true;
        }
        if (row < 0 || row >= rows){
            return false;
        }
        else {
            return tiles[row][col] == '#';
        }
    }

    public void draw(Graphics2D g){
        g.setColor(Color.gray);
        for(int row = 0; row < rows; row++){
            for(int col = 0; col < cols; col++){
                if (tiles[row][col] == '#'){
                    g.fillRect(col * TILE, row * TILE, TILE, TILE);
                }
            }
        }
        for (Coin coin : coins) {
            coin.draw(g);
        }
        for (Enemy enemy : enemies) {
            enemy.draw(g);
        }
        for (Enemy enemy : enemies) { enemy.draw(g); }
    }

    public void setStart(double x, double y){
        startX = x;
        startY = y;
    }
    public double getStartX(){return startX;}
    public double getStartY(){return startY;}
    public int getCols(){return cols;}
    public int getRows(){return rows;}

    private final List<Coin> coins = new ArrayList<>();
    public List<Coin> getCoins() { return coins; }

    public List<Enemy> getEnemies() { return enemies; }
}

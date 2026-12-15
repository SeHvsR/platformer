package level;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import entities.Coin;
import entities.Enemy;

public class LevelLoader {
    
    public static Level load(String path){

        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            int rows = lines.size();
            int cols = lines.get(0).length();
            char[][] tiles = new char[rows][cols];
            double startX = 0;
            double startY = 0;
            List <Coin> coins = new ArrayList<>();
            List<Enemy> enemies = new ArrayList<>();
            
            for (int row = 0; row < rows; row++){
                for (int col = 0; col < cols; col++){
                    char tile = lines.get(row).charAt(col);
                    tiles[row][col] = tile;
                    if (tile == 'P') {
                        startX = col * Level.TILE;
                        startY = row * Level.TILE;
                        tiles[row][col] = '.';
                    }
                    if (tile == 'o'){
                        coins.add(new Coin(col * Level.TILE + 8, row * Level.TILE + 8));
                        tiles[row][col] = '.';
                    }
                    if (tile == 'E'){
                        enemies.add(new Enemy(col * Level.TILE, row * Level.TILE));
                        tiles[row][col] = '.';
                    }
                }
            }

            Level level = new Level(tiles);
            level.getCoins().addAll(coins);
            level.getEnemies().addAll(enemies);
            level.setStart(startX, startY);
            return level;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load level from " + path, e);
        }
    }
}

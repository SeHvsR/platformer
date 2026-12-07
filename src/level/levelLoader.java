package level;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class levelLoader {
    
    public static Level load(String path){

        try {
            List<String> lines = Files.readAllLines(Paths.of(path));
            int rows = lines.size();
            int cols = lines.get(0).length();
            char[][] tiles = new char[rows][cols];
            double startX = 0;
            double startY = 0;
            
            for (int row = 0; row < rows; row++){
                for (int col = 0; col < cols; col++){
                    char tile = lines.get(row).charAt(col);
                    tiles[row][col] = tile;
                    if (tile == 'S') {
                        startX = col;
                        startY = row;
                    }
                }
            }

            Level level = new Level(tiles);
            level.setStart(startX, startY);
            return level;
        } catch (IOException e) {
            throw new RuntimeException("Failed to load level from " + path, e);
        }
    }
}

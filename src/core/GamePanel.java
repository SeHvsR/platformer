package core;

import javax.swing.JPanel;
import javax.swing.Timer;

import entities.Player;
import level.Level;
import level.LevelLoader;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Font;

public class GamePanel extends JPanel implements ActionListener{

    private final Level level = LevelLoader.load("res/levels/level1.txt");
    private final Player player = new Player(level.getStartX(), level.getStartY());
    private final Input input = new Input();
    private final Timer timer = new Timer(16, this);
    private final Camera camera = new Camera();
    private int score = 0;

    public GamePanel(){
        setPreferredSize(new Dimension(800, 600));
        setFocusable(true);
        addKeyListener(input);
    }
    
    @Override 
    protected void paintComponent (Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.translate(-(int) camera.getX(), 0);
        level.draw(g2); 
        player.draw(g2);
        g2.translate((int) camera.getX(), 0);

        g2.setColor(Color.black);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Score: " + score, 20, 30);
    }

    public void start(){
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        update();
        repaint();
    }

    private void update() {
        player.update(input, level);
        camera.follow(player, level.getCols() * Level.TILE, 800);
        level.getCoins().removeIf(coin -> {
            if (player.getBounds().intersects(coin.getBounds())){
                score++;
                return true;
            }
            return false;
        });

        for (Enemy enemy : level.getEnemies()){
            
        }
    }
}
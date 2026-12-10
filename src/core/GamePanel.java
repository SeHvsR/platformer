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

public class GamePanel extends JPanel implements ActionListener{

    private final Level level = LevelLoader.load("res/levels/level1.txt");
    private final Player player = new Player(level.getStartX(), level.getStartY());
    private final Input input = new Input();
    private final Timer timer = new Timer(16, this);

    public GamePanel(){
        setPreferredSize(new Dimension(800, 600));
        setFocusable(true);
        addKeyListener(input);
    }
    
    @Override 
    protected void paintComponent (Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g; 
        player.draw(g2);
        level.draw(g2);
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
    }
}
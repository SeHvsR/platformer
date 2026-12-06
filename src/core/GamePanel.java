package core;

import javax.swing.JPanel;
import javax.swing.Timer;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel implements ActionListener{

    private final Timer timer = new Timer(16, this);
    private double x = 100;

    public GamePanel() {
        this.setPreferredSize(new Dimension(800, 600));   
    }
    
    @Override 
    protected void paintComponent (Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g; 
        g2.setColor(Color.BLUE);
        g2.fillRect((int) x, 0, 50, 50);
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
        x += 2;
        if (x > 800){
            x =0;
        }
    }
}

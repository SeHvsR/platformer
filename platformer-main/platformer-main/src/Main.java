import core.GamePanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("Platfomer");
                GamePanel gamepanel = new GamePanel();
                frame.add(gamepanel);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
                
                gamepanel.start();
            });
    }
}
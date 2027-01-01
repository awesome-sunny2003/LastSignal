import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("LAST SIGNAL");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setMinimumSize(new Dimension(800, 600));
            window.setResizable(true);

            GamePanel game = new GamePanel();
            window.add(game);

            window.setSize(1100, 750);
            window.setLocationRelativeTo(null);
            window.setExtendedState(JFrame.MAXIMIZED_BOTH);
            window.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}

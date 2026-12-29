import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;

public class GamePanel extends JPanel {

    int playerX = 100;
    int playerY = 100;

    int playerSpeed = 5;

    boolean up, down, left, right;

    public GamePanel() {

        setBackground(Color.BLACK);
        setFocusable(true);

        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                int key = e.getKeyCode();

                if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
                    up = true;
                }

                if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                    down = true;
                }

                if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                    left = true;
                }

                if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                    right = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {

                int key = e.getKeyCode();

                if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
                    up = false;
                }

                if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                    down = false;
                }

                if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
                    left = false;
                }

                if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
                    right = false;
                }
            }
        });

        Timer gameTimer = new Timer(16, e -> updateGame());
        gameTimer.start();
    }

    private void updateGame() {

    if (up) playerY -= playerSpeed;
    if (down) playerY += playerSpeed;
    if (left) playerX -= playerSpeed;
    if (right) playerX += playerSpeed;

    // Prevent player from leaving the screen

    if (playerX < 0) {
        playerX = 0;
    }

    if (playerY < 0) {
        playerY = 0;
    }

    if (playerX > getWidth() - 40) {
        playerX = getWidth() - 40;
    }

    if (playerY > getHeight() - 40) {
        playerY = getHeight() - 40;
    }

    repaint();
} 

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(Color.GREEN);
        g2.drawString("LAST SIGNAL", 450, 50);

        g2.setColor(Color.CYAN);
        g2.fillRect(playerX, playerY, 40, 40);

        g2.setColor(Color.WHITE);
        g2.drawString("PLAYER", playerX, playerY - 10);
    }
}
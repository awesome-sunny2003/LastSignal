
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel {

    private final Player player = new Player(55, 65);
    private final GameMap map = new GameMap();

    private final ArrayList<Battery> batteries = new ArrayList<>();
    private final ArrayList<Monster> monsters = new ArrayList<>();

    private int level = 1;
    private int collected = 0;
    private int protectionTicks = 180;

    private boolean up, down, left, right;
    private boolean started = false;
    private boolean paused = false;
    private boolean finished = false;
    private boolean gameOver = false;

    private final Timer timer;

    public GamePanel() {
        setPreferredSize(new Dimension(1000, 700));
        setBackground(new Color(10, 15, 23));

        setupKeys();
        loadLevel();

        timer = new Timer(16, e -> updateGame());
        timer.start();
    }

    // KEYBOARD CONTROLS

    private void setupKeys() {

        bind("pressed W", "upOn", () -> up = true);
        bind("released W", "upOff", () -> up = false);

        bind("pressed S", "downOn", () -> down = true);
        bind("released S", "downOff", () -> down = false);

        bind("pressed A", "leftOn", () -> left = true);
        bind("released A", "leftOff", () -> left = false);

        bind("pressed D", "rightOn", () -> right = true);
bind("released D", "rightOff", () -> right = false);
        bind("pressed UP", "arrowUpOn", () -> up = true);
        bind("released UP", "arrowUpOff", () -> up = false);

        bind("pressed DOWN", "arrowDownOn", () -> down = true);
        bind("released DOWN", "arrowDownOff", () -> down = false);

        bind("pressed LEFT", "arrowLeftOn", () -> left = true);
        bind("released LEFT", "arrowLeftOff", () -> left = false);

        bind("pressed RIGHT", "arrowRightOn", () -> right = true);
        bind("released RIGHT", "arrowRightOff", () -> right = false);

        getInputMap(WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "start");

        getActionMap().put("start", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!started || finished || gameOver) {
                    restart();
                }
            }
        });

        bind("pressed P", "pause", () -> {
            if (started && !finished && !gameOver) {
                paused = !paused;
                up = down = left = right = false;
            }
        });

        bind("pressed R", "restart", this::restart);
    }

    private void bind(String stroke, String name, Runnable action) {
        getInputMap(WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(stroke), name);

        getActionMap().put(name, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    // LEVEL MANAGEMENT

    private void loadLevel() {

        collected = 0;
        player.reset(55, 65);
        map.loadLevel(level);

        protectionTicks = 180;

        batteries.clear();
        monsters.clear();

        int[][] positions;

        if (level == 1) {
            positions = new int[][] {
                {680, 80}, {680, 480}, {90, 480}
            };

            monsters.add(new Monster(720, 500, 1));

        } else if (level == 2) {
            positions = new int[][] {
                {110, 450}, {390, 100},
                {680, 450}, {680, 100}
            };

            monsters.add(new Monster(720, 500, 2));
            monsters.add(new Monster(400, 500, 1));

        } else {
            positions = new int[][] {
                {100, 450}, {350, 100},
                {650, 100}, {650, 450},
                {390, 450}
            };

            monsters.add(new Monster(720, 500, 3));
            monsters.add(new Monster(400, 500, 2));
            monsters.add(new Monster(720, 100, 2));
        }

        for (int[] p : positions) {
            batteries.add(new Battery(p[0], p[1]));
        }
    }

    // GAME UPDATE

    private void updateGame() {

        if (!started || paused || finished || gameOver) {
            repaint();
            return;
        }

        int dx = (right ? 1 : 0) - (left ? 1 : 0);
        int dy = (down ? 1 : 0) - (up ? 1 : 0);

        player.move(dx, dy, map);

        for (Battery battery : batteries) {
            if (!battery.isCollected()
                    && player.getBounds().intersects(
                            battery.getBounds())) {

                battery.collect();
                collected++;
            }
        }

        if (protectionTicks > 0) {
            protectionTicks--;
        } else {
            for (Monster monster : monsters) {
                monster.chase(player, map);

                if (player.getBounds().intersects(
                        monster.getBounds())) {
                    gameOver = true;
                    break;
                }
            }
        }

        if (!gameOver && collected == batteries.size()
                && player.getBounds().intersects(map.getExit())) {

            if (level < 3) {
                level++;
                loadLevel();
            } else {
                finished = true;
            }
        }

        repaint();
    }

    // RESTART

    private void restart() {

        level = 1;
        started = true;
        paused = false;
        finished = false;
        gameOver = false;

        up = down = left = right = false;

        loadLevel();
        repaint();
    }

    // DRAW GAME

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        double sx = getWidth() / 800.0;
        double sy = getHeight() / 600.0;

        g2.scale(sx, sy);

        map.draw(g2);

        for (Battery battery : batteries) {
            battery.draw(g2);
        }

        for (Monster monster : monsters) {
            monster.draw(g2);
        }

        player.draw(g2);

        drawHUD(g2);

        if (!started) {
            drawOverlay(g2, "LAST SIGNAL",
                    "Press ENTER to start your mission");

        } else if (paused) {
            drawOverlay(g2, "PAUSED",
                    "Press P to continue");

        } else if (gameOver) {
            drawOverlay(g2, "GAME OVER",
                    "The monster caught you! Press ENTER to retry");

        } else if (finished) {
            drawOverlay(g2, "YOU WIN!",
                    "You survived all three levels! Press ENTER to play again");
        }

        g2.dispose();
    }

    // HUD

    private void drawHUD(Graphics2D g2) {

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 17));

        g2.drawString("LAST SIGNAL", 20, 25);

        g2.setFont(new Font("Arial", Font.PLAIN, 14));

        g2.drawString("LEVEL " + level + " / 3", 350, 25);

        g2.drawString("BATTERIES: " + collected
                + " / " + batteries.size(), 620, 25);

        g2.drawString("WASD / ARROWS: MOVE", 20, 580);
        g2.drawString("P: PAUSE    R: RESTART", 590, 580);

        if (protectionTicks > 0 && started) {
            g2.setColor(Color.CYAN);
            g2.drawString("PROTECTED: "
                    + ((protectionTicks + 59) / 60) + "s", 350, 580);
        }

        if (collected < batteries.size()) {
            g2.setColor(Color.ORANGE);
            g2.drawString("EXIT LOCKED", 680, 550);
        } else {
            g2.setColor(Color.GREEN);
            g2.drawString("EXIT UNLOCKED!", 665, 550);
        }
    }

    // OVERLAY

    private void drawOverlay(Graphics2D g2,
            String title, String message) {

        g2.setColor(new Color(0, 0, 0, 210));
        g2.fillRect(0, 0, 800, 600);

        g2.setFont(new Font("Arial", Font.BOLD, 38));
        g2.setColor(Color.CYAN);

        FontMetrics fm = g2.getFontMetrics();

        g2.drawString(title,
                (800 - fm.stringWidth(title)) / 2, 260);

        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        g2.setColor(Color.WHITE);

        fm = g2.getFontMetrics();

        g2.drawString(message,
                (800 - fm.stringWidth(message)) / 2, 305);
    }
}

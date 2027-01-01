import java.awt.*;

public class Battery {
    private final int x, y;
    private boolean collected = false;

    public Battery(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 22, 30);
    }

    public boolean isCollected() {
        return collected;
    }

    public void collect() {
        collected = true;
    }

    public void draw(Graphics2D g) {
        if (collected) return;

        g.setColor(Color.YELLOW);
        g.fillRoundRect(x, y, 22, 30, 5, 5);
        g.setColor(Color.ORANGE);
        g.fillRect(x + 7, y - 4, 8, 4);
        g.setColor(Color.DARK_GRAY);
        g.drawLine(x + 12, y + 5, x + 7, y + 16);
        g.drawLine(x + 7, y + 16, x + 15, y + 16);
        g.drawLine(x + 15, y + 16, x + 9, y + 25);
    }
}

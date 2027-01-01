
import java.awt.*;

public class Player {
    private int x, y;
    private final int size = 30;
    private final int speed = 4;

    public Player(int x, int y) {
        reset(x, y);
    }

    public void reset(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public void move(int dx, int dy, GameMap map) {
        int nx = x + dx * speed;
        int ny = y + dy * speed;

        if (dx != 0 && dy != 0) {
            nx = x + (int)(dx * speed * 0.7071);
            ny = y + (int)(dy * speed * 0.7071);
        }

        if (map.canMove(new Rectangle(nx, y, size, size))) x = nx;
        if (map.canMove(new Rectangle(x, ny, size, size))) y = ny;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(0, 255, 255));
        g.fillRoundRect(x, y, size, size, 8, 8);
        g.setColor(Color.WHITE);
        g.drawRoundRect(x, y, size, size, 8, 8);
    }
}

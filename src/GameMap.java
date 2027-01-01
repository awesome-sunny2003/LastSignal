import java.awt.*;
import java.util.ArrayList;

public class GameMap {
    private final ArrayList<Rectangle> walls = new ArrayList<>();
    private final Rectangle exit = new Rectangle(735, 260, 40, 65);

    
public void loadLevel(int level) {
    walls.clear();

    if (level == 1) {
        walls.add(new Rectangle(180, 35, 20, 165));
        walls.add(new Rectangle(180, 280, 20, 280));
        walls.add(new Rectangle(350, 120, 20, 380));
        walls.add(new Rectangle(520, 35, 20, 150));
        walls.add(new Rectangle(520, 265, 20, 295));
        walls.add(new Rectangle(240, 200, 110, 20));
        walls.add(new Rectangle(410, 410, 110, 20));

    } else if (level == 2) {
        walls.add(new Rectangle(140, 120, 20, 400));
        walls.add(new Rectangle(300, 35, 20, 380));
        walls.add(new Rectangle(470, 180, 20, 380));
        walls.add(new Rectangle(620, 35, 20, 350));
        walls.add(new Rectangle(160, 260, 140, 20));

        // Moved down to create a passage.
        walls.add(new Rectangle(490, 430, 130, 20));

    } else {
        walls.add(new Rectangle(180, 35, 20, 380));
        walls.add(new Rectangle(350, 180, 20, 380));
        walls.add(new Rectangle(520, 35, 20, 380));
        walls.add(new Rectangle(200, 180, 150, 20));
        walls.add(new Rectangle(370, 390, 150, 20));
        walls.add(new Rectangle(540, 180, 100, 20));
    }
}


    public boolean canMove(Rectangle r) {
        if (r.x < 10 || r.y < 40 ||
            r.x + r.width > 790 || r.y + r.height > 560) return false;

        for (Rectangle wall : walls) {
            if (r.intersects(wall)) return false;
        }
        return true;
    }

    public Rectangle getExit() {
        return exit;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(19, 29, 39));
        g.fillRect(10, 40, 780, 520);

        g.setColor(new Color(35, 49, 59));
        for (int x = 10; x < 790; x += 40)
            g.drawLine(x, 40, x, 560);
        for (int y = 40; y < 560; y += 40)
            g.drawLine(10, y, 790, y);

        g.setColor(new Color(90, 105, 117));
        for (Rectangle r : walls) {
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        g.setColor(new Color(30, 220, 100));
        g.fillRoundRect(exit.x, exit.y, exit.width, exit.height, 5, 5);
        g.setColor(Color.WHITE);
        g.drawRect(exit.x, exit.y, exit.width, exit.height);
        g.drawString("EXIT", exit.x - 2, exit.y - 8);
    }
}

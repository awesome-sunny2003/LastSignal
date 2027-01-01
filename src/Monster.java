
import java.awt.*;
import java.util.*;

public class Monster {

    private int x, y;
    private final int size = 30;
    private final int speed;

    private int nextX, nextY;
    private int pathTimer = 0;

    private static final int GRID = 10;
    private static final int COLS = 80;
    private static final int ROWS = 54;

    public Monster(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;

        nextX = x;
        nextY = y;
    }

    public void chase(Player player, GameMap map) {

        pathTimer++;

        // Find a new route periodically.
        if (pathTimer >= 10 || 
            (Math.abs(x - nextX) <= speed &&
             Math.abs(y - nextY) <= speed)) {

            pathTimer = 0;
            findPath(player, map);
        }

        // Move towards the next path position.
        int dx = nextX - x;
        int dy = nextY - y;

        int moveX = Integer.compare(dx, 0) * Math.min(speed, Math.abs(dx));
        int moveY = Integer.compare(dy, 0) * Math.min(speed, Math.abs(dy));

        if (map.canMove(new Rectangle(
                x + moveX, y, size, size))) {
            x += moveX;
        }

        if (map.canMove(new Rectangle(
                x, y + moveY, size, size))) {
            y += moveY;
        }
    }

    private void findPath(Player player, GameMap map) {

        int startX = Math.max(1, Math.min(COLS - 2,
                Math.round(x / (float) GRID)));

        int startY = Math.max(4, Math.min(ROWS - 4,
                Math.round(y / (float) GRID)));

        int targetX = Math.max(1, Math.min(COLS - 2,
                Math.round(player.getX() / (float) GRID)));

        int targetY = Math.max(4, Math.min(ROWS - 4,
                Math.round(player.getY() / (float) GRID)));

        boolean[][] visited = new boolean[COLS][ROWS];
        Point[][] parent = new Point[COLS][ROWS];

        Queue<Point> queue = new LinkedList<>();

        Point start = new Point(startX, startY);
        Point target = new Point(targetX, targetY);

        queue.add(start);
        visited[startX][startY] = true;

        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        boolean found = false;

        while (!queue.isEmpty()) {

            Point current = queue.poll();

            if (current.equals(target)) {
                found = true;
                break;
            }

            for (int[] direction : directions) {

                int nx = current.x + direction[0];
                int ny = current.y + direction[1];

                if (nx < 1 || nx >= COLS - 1 ||
                    ny < 4 || ny >= ROWS - 3) {
                    continue;
                }

                if (visited[nx][ny]) {
                    continue;
                }

                Rectangle nextPosition = new Rectangle(
                    nx * GRID,
                    ny * GRID,
                    size,
                    size
                );

                if (map.canMove(nextPosition)) {

                    visited[nx][ny] = true;
                    parent[nx][ny] = current;

                    queue.add(new Point(nx, ny));
                }
            }
        }

        if (!found) {
            return;
        }

        // Trace backwards to find the first step.
        Point current = target;

        while (parent[current.x][current.y] != null &&
               !parent[current.x][current.y].equals(start)) {

            current = parent[current.x][current.y];
        }

        if (parent[current.x][current.y] != null) {
            nextX = current.x * GRID;
            nextY = current.y * GRID;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public void draw(Graphics2D g) {

        g.setColor(new Color(190, 25, 45));
        g.fillOval(x, y, size, size);

        g.setColor(Color.WHITE);
        g.fillOval(x + 6, y + 8, 6, 6);
        g.fillOval(x + 18, y + 8, 6, 6);

        g.setColor(Color.BLACK);
        g.fillOval(x + 8, y + 10, 3, 3);
        g.fillOval(x + 20, y + 10, 3, 3);
    }
}

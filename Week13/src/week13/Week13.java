
package week13;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

class MinBall {

    private int x;
    private int y;
    private final int radius = 5;

    public MinBall(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x - radius, y - radius,
                   radius * 2, radius * 2);
    }
}

class Ball {

    private int x;
    private int y;
    private final int radius = 10;

    public Ball(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void moveToward(int targetX, int targetY, int step) {

        int dx = targetX - x;
        int dy = targetY - y;

        if (Math.abs(dx) <= step) {
            x = targetX;
        } else {
            x += (dx > 0) ? step : -step;
        }

        if (Math.abs(dy) <= step) {
            y = targetY;
        } else {
            y += (dy > 0) ? step : -step;
        }
    }

    public void drawBall(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillOval(x - radius, y - radius,
                   radius * 2, radius * 2);
    }
}

public class Week13 extends JPanel {

    private Ball ball;
    private MinBall minBall;

    private Integer targetX = null;
    private Integer targetY = null;

    private boolean initialized = false;

    Timer timer = new Timer(15, null);

    public Week13() {

        // Timer Action
        timer.addActionListener(e -> {

            if (ball == null || targetX == null || targetY == null) {
                timer.stop();
                return;
            }

            ball.moveToward(targetX, targetY, 3);

            if (ball.getX() == targetX &&
                ball.getY() == targetY) {

                minBall = null;

                timer.stop();
            }

            repaint();
        });

        // Mouse Listener
        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                targetX = e.getX();
                targetY = e.getY();

                minBall = new MinBall(targetX, targetY);

                if (!timer.isRunning()) {
                    timer.start();
                }

                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!initialized) {
            ball = new Ball(getWidth() / 2, getHeight() / 2);
            initialized = true;
        }

        ball.drawBall(g);

        if (minBall != null) {
            minBall.drawBall(g);
        }
    }

    public static void main(String[] args) {

        JFrame f = new JFrame("Ball");

        Week13 p = new Week13();

        f.add(p);

        f.setSize(500, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

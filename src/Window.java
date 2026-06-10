import controller.RobotController;
import observer.RobotObserver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Window extends JPanel implements RobotObserver {
    private double robX = 250, robY = 250, robHeading = 0;

    private final Set<Integer> pressedKeys = new HashSet<>();
    private final List<Point> path = new ArrayList<>();
    private final List<Point> obstacles = new ArrayList<>();

    private RobotController controller;

    public Window(RobotController controller) {
        this.controller = controller;
        JFrame frame = new JFrame("Радар Finch");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                controller.processKey(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
            }
        });
    }

    @Override
    public void onPositionUpdate(double robotX, double robotY, double heading) {
        this.robX = robotX;
        this.robY = robotY;
        this.robHeading = heading;

        path.add(new Point((int) robotX, (int) robotY));
        repaint();
    }

    @Override
    public void onObstacleDetected(double wallX, double wallY) {
        obstacles.add(new Point((int) wallX, (int) wallY));
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(new Color(0, 100, 255));
        for (Point p : path) {
            g2d.fillOval(p.x, p.y, 2, 2);
        }

        g2d.setColor(Color.RED);
        for (Point p : obstacles) {
            g2d.fillOval(p.x - 3, p.y - 3, 6, 6);
        }

        g2d.setColor(Color.GREEN);
        g2d.fillOval((int) robX - 10, (int) robY - 10, 20, 20);

        g2d.setColor(Color.YELLOW);
        int noseX = (int) (robX + Math.sin(Math.toRadians(robHeading)) * 15);
        int noseY = (int) (robY - Math.cos(Math.toRadians(robHeading)) * 15);
        g2d.drawLine((int) robX, (int) robY, noseX, noseY);
    }

    @Override
    public void onTelemetryUpdate(int sl, int sr, String dir) {
    }

    @Override
    public void onStateChanged(String stateName) {
        System.out.println(stateName);
    }
}
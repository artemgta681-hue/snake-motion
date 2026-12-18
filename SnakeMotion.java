import java.awt.*;
import java.awt.geom.Point2D;
import javax.swing.*;

public class SnakeMotion extends JPanel {
    private static final int RADIUS = 9;
    private static final int STEP = 10;
    private final Point2D.Double[] tail = new Point2D.Double[19];
    private double x = 320;
    private double y = 200;
    private double dx;
    private double dy;
    private double distanceToSample = STEP;
    private int nextSample;
    private long lastTick;

    private SnakeMotion(JSlider speed) {
        setPreferredSize(new Dimension(640, 400));
        setBackground(new Color(24, 32, 38));
        double angle = Math.random() * 2 * Math.PI;
        dx = Math.cos(angle);
        dy = Math.sin(angle);
        for (int i = 0; i < tail.length; i++) {
            tail[i] = new Point2D.Double(x, y);
        }
        lastTick = System.nanoTime();
        new Timer(16, event -> {
            long now = System.nanoTime();
            double seconds = Math.min((now - lastTick) / 1e9, 0.05);
            lastTick = now;
            advance(speed.getValue() * seconds);
            repaint();
        }).start();
    }

    private void advance(double distance) {
        double right = getWidth() - RADIUS;
        double bottom = getHeight() - RADIUS;
        if (right <= RADIUS || bottom <= RADIUS) {
            return;
        }
        x = Math.max(RADIUS, Math.min(x, right));
        y = Math.max(RADIUS, Math.min(y, bottom));

        // Stop at each wall or tail sample before continuing the same tick.
        while (distance > 0) {
            double toX = dx == 0 ? Double.POSITIVE_INFINITY
                    : ((dx > 0 ? right : RADIUS) - x) / dx;
            double toY = dy == 0 ? Double.POSITIVE_INFINITY
                    : ((dy > 0 ? bottom : RADIUS) - y) / dy;
            double move = Math.min(Math.min(distance, distanceToSample), Math.min(toX, toY));
            x += dx * move;
            y += dy * move;
            distance -= move;
            distanceToSample -= move;

            if (move == toX) {
                x = dx > 0 ? right : RADIUS;
                dx = -dx;
            }
            if (move == toY) {
                y = dy > 0 ? bottom : RADIUS;
                dy = -dy;
            }
            if (distanceToSample == 0) {
                tail[nextSample].setLocation(x, y);
                nextSample = (nextSample + 1) % tail.length;
                distanceToSample = STEP;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(76, 184, 126));
        for (Point2D.Double point : tail) {
            drawSegment(g, point.x, point.y);
        }
        g.setColor(new Color(156, 240, 172));
        drawSegment(g, x, y);
        g.dispose();
    }

    private void drawSegment(Graphics2D g, double centerX, double centerY) {
        g.fillOval((int) Math.round(centerX) - RADIUS,
                (int) Math.round(centerY) - RADIUS, 2 * RADIUS, 2 * RADIUS);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JSlider speed = new JSlider(30, 480, 180);
            JLabel label = new JLabel("Скорость: 180 пикс/с");
            speed.addChangeListener(event ->
                    label.setText("Скорость: " + speed.getValue() + " пикс/с"));
            JPanel controls = new JPanel(new BorderLayout(12, 0));
            controls.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
            controls.add(label, BorderLayout.WEST);
            controls.add(speed, BorderLayout.CENTER);

            JFrame frame = new JFrame("Змейка");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new SnakeMotion(speed), BorderLayout.CENTER);
            frame.add(controls, BorderLayout.SOUTH);
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

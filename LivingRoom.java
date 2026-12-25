import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class LivingRoom extends JPanel {
    private static final int WIDTH = 720;
    private static final int HEIGHT = 540;
    private final Random random = new Random();
    private final List<Snowflake> snow = new ArrayList<>();
    private double time = 0;

    public LivingRoom() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        for (int i = 0; i < 90; i++) {
            snow.add(new Snowflake(random));
        }

        Timer timer = new Timer(33, event -> {
            time += 1.0 / 30;

            for (Snowflake flake : snow) {
                flake.update(random);
            }

            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(62, 42, 58));
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(new Color(92, 58, 40));
        g.fillRect(0, 430, WIDTH, 110);

        drawWindow(g);
        drawFireplace(g);
        drawTree(g);
        drawCat(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 28));
        g.drawString("Christmas Eve in Java", 225, 50);
    }

    private void drawWindow(Graphics g) {
        g.setColor(new Color(20, 28, 66));
        g.fillRect(60, 80, 190, 220);

        g.setColor(new Color(120, 78, 48));
        g.drawRect(60, 80, 190, 220);
        g.drawLine(155, 80, 155, 300);
        g.drawLine(60, 190, 250, 190);

        g.setColor(new Color(245, 226, 160));
        g.fillOval(195, 100, 34, 34);

        g.setColor(new Color(20, 28, 66));
        g.fillOval(208, 94, 32, 32);

        g.setColor(Color.WHITE);
        for (Snowflake flake : snow) {
            g.fillOval((int) flake.x, (int) flake.y, flake.size, flake.size);
        }
    }

    private void drawFireplace(Graphics g) {
        g.setColor(new Color(116, 55, 48));
        g.fillRect(300, 250, 190, 190);

        g.setColor(new Color(35, 22, 22));
        g.fillRect(340, 315, 110, 125);

        int flicker = (int) (Math.sin(time * 11) * 8) + random.nextInt(7);

        g.setColor(new Color(238, 111, 36));
        g.fillOval(360, 350 - flicker, 70, 85 + flicker);

        g.setColor(new Color(250, 190, 64));
        g.fillOval(380, 380 - flicker, 32, 58 + flicker);

        g.setColor(new Color(190, 45, 60));
        g.fillRect(325, 270, 18, 42);
        g.fillRect(450, 270, 18, 42);
    }

    private void drawTree(Graphics g) {
        g.setColor(new Color(35, 105, 67));
        g.fillPolygon(new int[] {610, 545, 675}, new int[] {105, 235, 235}, 3);
        g.fillPolygon(new int[] {610, 530, 690}, new int[] {175, 330, 330}, 3);
        g.fillPolygon(new int[] {610, 515, 705}, new int[] {255, 430, 430}, 3);

        g.setColor(new Color(105, 67, 38));
        g.fillRect(598, 430, 24, 38);

        Color[] bulbColors = {
            new Color(255, 90, 90),
            new Color(255, 205, 80),
            new Color(100, 200, 255),
            new Color(255, 140, 210)
        };

        int[][] bulbs = {
            {610, 150}, {585, 205}, {638, 215}, {565, 285}, {610, 300},
            {660, 300}, {545, 375}, {600, 385}, {665, 380}, {625, 340}
        };

        for (int i = 0; i < bulbs.length; i++) {
            double glow = (Math.sin(time * 4 + i) + 1) / 2;
            int size = glow > 0.55 ? 13 : 8;

            g.setColor(bulbColors[i % bulbColors.length]);
            g.fillOval(bulbs[i][0] - size / 2, bulbs[i][1] - size / 2, size, size);
        }

        g.setColor(new Color(255, 220, 90));
        g.setFont(new Font("SansSerif", Font.BOLD, 34));
        g.drawString("*", 600, 112);
    }

    private void drawCat(Graphics g) {
        g.setColor(new Color(126, 72, 96));
        g.fillRoundRect(82, 360, 150, 92, 28, 28);
        g.fillRoundRect(70, 400, 42, 62, 20, 20);
        g.fillRoundRect(202, 400, 42, 62, 20, 20);

        int breath = (int) (Math.sin(time * 2) * 2);

        g.setColor(new Color(238, 190, 140));
        g.fillOval(112, 392 + breath, 88, 42);
        g.fillOval(178, 382 + breath, 38, 38);
        g.fillPolygon(
            new int[] {184, 190, 198},
            new int[] {386 + breath, 368 + breath, 386 + breath},
            3
        );
        g.fillPolygon(
            new int[] {202, 210, 216},
            new int[] {386 + breath, 368 + breath, 388 + breath},
            3
        );

        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));

        int floatUp = (int) ((time * 18) % 36);
        g.drawString("Z", 226, 378 - floatUp);

        g.setFont(new Font("SansSerif", Font.BOLD, 14));
        g.drawString("Z", 244, 362 - floatUp);
    }

    private static class Snowflake {
        double x;
        double y;
        double speed;
        int size;

        Snowflake(Random random) {
            reset(random, true);
        }

        void reset(Random random, boolean anywhere) {
            x = 65 + random.nextInt(180);
            y = anywhere ? 85 + random.nextInt(210) : 85;
            speed = 0.7 + random.nextDouble() * 1.6;
            size = 3 + random.nextInt(4);
        }

        void update(Random random) {
            y += speed;
            x += Math.sin(y / 18.0) * 0.35;

            if (y > 295) {
                reset(random, false);
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("LivingRoom.java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new LivingRoom());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

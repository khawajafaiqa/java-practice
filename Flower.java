
import javax.swing.*;
import java.awt.*;

public class Flower extends JPanel {

    int x = 0;
    double angle = 0;

    Flower() {
        Timer timer = new Timer(30, e -> {
            x += 2;
            angle += 0.05;

            if (x > getWidth())
                x = -100;

            repaint();
        });
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(new Color(245, 235, 250));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.translate(x, 0);

        // Stem
        g2.setColor(new Color(70, 150, 90));
        g2.setStroke(new BasicStroke(5));
        g2.drawLine(50, 180, 50, 300);

        // Leaves
        g2.setColor(new Color(120, 190, 130));
        g2.fillOval(5, 230, 45, 20);
        g2.fillOval(50, 260, 45, 20);

        // Flower petals
        g2.translate(50, 150);
        g2.rotate(Math.sin(angle) * 0.15);

        g2.setColor(new Color(255, 160, 195));

        for (int i = 0; i < 8; i++) {
            g2.rotate(Math.PI / 4);
            g2.fillOval(-15, -65, 30, 55);
        }

        // Centre
        g2.setColor(new Color(255, 210, 90));
        g2.fillOval(-20, -20, 40, 40);

        g2.dispose();
    }
    public static void main(String[] args) {
        JFrame f= new JFrame("Moving Flower");
        f.add(new Flower());
        f.setSize(500,400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }}
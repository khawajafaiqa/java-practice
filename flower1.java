
import javax.swing.*;
import java.awt.*;

public class flower1 extends JPanel {

    double angle = 0;

    flower1() {
        Timer timer = new Timer(30, e -> {
            angle += 0.02;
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

        setBackground(new Color(245, 235, 250));

        g2.setColor(new Color(70, 130, 80));
        g2.setStroke(new BasicStroke(5));
        g2.drawLine(200, 210, 200, 350);

        g2.setColor(new Color(120, 190, 130));
        g2.fillOval(130, 260, 75, 30);
        g2.fillOval(195, 290, 75, 30);

        g2.translate(200, 150);
        g2.rotate(Math.sin(angle) * 0.08);

        for (int i = 0; i < 8; i++) {
            g2.rotate(Math.PI / 4);
            g2.setColor(new Color(255, 160, 190));
            g2.fillOval(-20, -85, 40, 75);
        }

        g2.setColor(new Color(255, 210, 90));
        g2.fillOval(-25, -25, 50, 50);

        g2.setColor(Color.WHITE);
        g2.fillOval(-10, -12, 8, 8);

        g2.dispose();
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Dreamy Flower 🌸");
        f.add(new Flower());
        f.setSize(400, 450);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}

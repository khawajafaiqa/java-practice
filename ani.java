
import javax.swing.*;
import java.awt.*;

public class ani extends JPanel {

    int x = 0;

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        g.fillOval(x, 100, 50, 50);
    }

    public ani() {
        Timer t = new Timer(10, e -> {
            x += 2;

            if (x > getWidth()) {
                x = 0;
            }

            repaint();
        });

        t.start();
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Java Animation");

        ani a = new ani();

        f.add(a);
        f.setSize(500, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}


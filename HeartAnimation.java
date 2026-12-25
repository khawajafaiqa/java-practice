
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.net.URL;

public class HeartAnimation {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Webcam Test");
        JLabel screen = new JLabel();
        frame.add(screen);
        frame.setSize(640, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        try {
            URL url = new URL("https://dummyimage.com/1x1/000/000");
            // Webcam test needs a webcam library.
            // This program checks that Java can open a window.
            screen.setText("Java window opened! Webcam library needed next.");
            screen.setHorizontalAlignment(JLabel.CENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

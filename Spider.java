import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Spider extends JPanel implements MouseMotionListener{
    double bodyX=200, bodyY=300;
    double targetX=450, targetY=300;
    double time = 0;
    public Spider(){
        setBackground(new Color(13,17,23));
        addMouseMotionListener(this);
        new Timer(16, e -> {
            time += 0.05;
            bodyX += (targetX -bodyX) * 0.04;
            bodyY += (targetY -bodyY) * 0.04;
            repaint();
        }).start();}
        public void mouseMoved(MouseEvent e){
            targetX = e.getX();
            targetY = e.getY();
        }    
        public void mouseDragged(MouseEvent e){
            mouseMoved(e);
        }
Point solveKnee(double hipX, double hipY, double footX, double footY, int side) {
        double femur = 105, tibia = 135;
        double dx = footX - hipX, dy = footY - hipY;
        double dist = Math.min(Math.hypot(dx, dy), femur + tibia - 1);
        double angle = Math.atan2(dy, dx);
        double bend = Math.acos((femur * femur + dist * dist - tibia * tibia)
                / (2 * femur * dist));
        double kneeAngle = angle + side * bend;
        return new Point((int) (hipX + femur * Math.cos(kneeAngle)),
                (int) (hipY + femur * Math.sin(kneeAngle)));
    }
    Point solveKnee(double hipX, double hipY, double footX, double footY, int side) {
        double femur = 105, tibia = 135;
        double dx = footX - hipX, dy = footY - hipY;
        double dist = Math.min(Math.hypot(dx, dy), femur + tibia - 1);
        double angle = Math.atan2(dy, dx);
        double bend = Math.acos((femur * femur + dist * dist - tibia * tibia)
                / (2 * femur * dist));
        double kneeAngle = angle + side * bend;
        return new Point((int) (hipX + femur * Math.cos(kneeAngle)),
                (int) (hipY + femur * Math.sin(kneeAngle)));
    }
protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        double heading = Math.atan2(targetY - bodyY, targetX - bodyX);

        for (int side = -1; side <= 1; side += 2) {
            for (int i = 0; i < 4; i++) {
                double spread = -1.05 + i * 0.62;
                double angle = heading + side * 1.25 + spread * 0.55;
                double reach = 150 + 28 * Math.sin(time * 2 + i * 1.7
                        + (side < 0 ? 0 : Math.PI));
                double footX = bodyX + Math.cos(angle) * reach;
                double footY = bodyY + Math.sin(angle) * reach * 0.82;
                double hipX = bodyX + Math.cos(heading + side * 1.35) * 24;
                double hipY = bodyY + Math.sin(heading + side * 1.35) * 18;
                Point knee = solveKnee(hipX, hipY, footX, footY, side);

                g2.setColor(Color.WHITE);
                g2.drawLine((int) hipX, (int) hipY, knee.x, knee.y);
                g2.drawLine(knee.x, knee.y, (int) footX, (int) footY);
                g2.setColor(new Color(255, 40, 70));
                g2.fillOval(knee.x - 7, knee.y - 7, 14, 14);
            }
        }g2.setColor(new Color(35, 20, 40));
        g2.fillOval((int) bodyX - 55, (int) bodyY - 34, 95, 68);
        g2.setColor(new Color(255, 40, 70));
        g2.drawOval((int) bodyX - 55, (int) bodyY - 34, 95, 68);
        g2.fillOval((int) bodyX + 18, (int) bodyY - 18, 16, 16);
        g2.fillOval((int) bodyX + 18, (int) bodyY + 4, 16, 16);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Monospaced", Font.BOLD, 18));
        g2.drawString("[OK] 8-leg solver active | prey_target = CURSOR", 24, 40);
        g2.setColor(new Color(255, 90, 90));
        g2.drawString("[FATAL] entity escaped sandbox", 24, 68);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Spider in Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 650);
        frame.add(new Spider());
        frame.setVisible(true);
    }
}
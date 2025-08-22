import javax.swing.*;
import java.awt.*;

public class testcase extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Face
        g.setColor(Color.YELLOW);
        g.fillOval(20, 20, 150, 150);

        // Eyes
        g.setColor(Color.BLACK);
        g.fillOval(50, 60, 15, 25);  // Left eye
        g.fillOval(120, 60, 15, 25); // Right eye

        // Nose (polygon)
        int x[] = {95, 85, 106, 95};
        int y[] = {85, 104, 104, 85};
        g.drawPolygon(x, y, 4);

        // Smile
        g.drawArc(55, 95, 78, 50, 0, -180);
        g.drawLine(50, 126, 60, 116);
        g.drawLine(128, 115, 139, 126);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Smiley Face Example");
        SmileyExc smiley = new SmileyExc();

        frame.add(smiley);
        frame.setSize(220, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;

public class SimpleHouseSwing extends JPanel {
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.drawRect(100, 150, 100, 100); 
        g.drawLine(100, 150, 150, 100); 
        g.drawLine(150, 100, 200, 150); 
        g.drawRect(140, 200, 20, 50);   
        g.drawRect(110, 170, 20, 20); 
        g.drawRect(170, 170, 20, 20); 
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple House");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.add(new SimpleHouseSwing());
        frame.setVisible(true);
    }
}

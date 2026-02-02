import java.applet.*;
import java.awt.*;

/*
<applet code="SimpleHouse" width=300 height=300>
</applet>
*/

public class SimpleHouse extends Applet {
    public void paint(Graphics g) {
        // House body (square)
        g.drawLine(100, 150, 100, 250); // Left wall
        g.drawLine(100, 250, 200, 250); // Bottom wall
        g.drawLine(200, 250, 200, 150); // Right wall
        g.drawLine(200, 150, 100, 150); // Top wall

        // Roof (triangle)
        g.drawLine(100, 150, 150, 100); // Left slope
        g.drawLine(150, 100, 200, 150); // Right slope

        // Door
        g.drawLine(140, 250, 140, 200); // Left side
        g.drawLine(140, 200, 160, 200); // Top
        g.drawLine(160, 200, 160, 250); // Right side
    }
}

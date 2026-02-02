import java.applet.Applet;
import java.awt.*;

/*
<applet code="BasicCalculatorUI" width=200 height=250>
</applet>
*/

public class BCalc extends Applet {
    public void init() {
        setLayout(new BorderLayout());

        // Display field
        TextField display = new TextField();
        add(display, BorderLayout.NORTH);

        // Panel with buttons in 4x4 grid
        Panel panel = new Panel();
        panel.setLayout(new GridLayout(4, 4));

        // Button labels
        String buttons[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        // Add buttons to panel
        for (int i = 0; i < buttons.length; i++) {
            panel.add(new Button(buttons[i]));
        }

        // Add panel to applet
        add(panel, BorderLayout.CENTER);
    }
}

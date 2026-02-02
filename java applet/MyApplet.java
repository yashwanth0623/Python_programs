import javax.swing.*;
import java.awt.*;

public class MyApplet extends JApplet {
    String message = "Default message";

    public void init() {
        // Get parameter from HTML
        String param = getParameter("message");
        if (param != null) {
            message = param;
        }

        // Setup GUI
        JLabel label = new JLabel(message);
        label.setFont(new Font("Arial", Font.BOLD, 20));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        add(label);
    }
}

import java.applet.Applet;
import java.awt.*;

/*
<applet code="SimpleCalculatorUI" width=300 height=200>
</applet>
*/

public class Calc extends Applet {
    TextField num1, num2, result;
    Button add, sub, mul, div;

    public void init() {
        // Labels
        Label l1 = new Label("Number 1:");
        Label l2 = new Label("Number 2:");
        Label l3 = new Label("Result:");

        // Text fields
        num1 = new TextField(10);
        num2 = new TextField(10);
        result = new TextField(10);

        // Operation buttons
        add = new Button("+");
        sub = new Button("-");
        mul = new Button("*");
        div = new Button("/");

        // Add components to applet
        add(l1); add(num1);
        add(l2); add(num2);
        add(l3); add(result);
        add(add); add(sub); add(mul); add(div);
    }
}

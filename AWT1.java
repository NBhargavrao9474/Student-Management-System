
import java.awt.*;
import java.awt.event.*;

public class AWT1 {

    public static void main(String[] args) {
        Frame frame = new Frame("AWT Example");
        Panel panel = new Panel();
        frame.setSize(300, 200);
        panel.setBackground(Color.WHITE);
        Label label = new Label("play road rash");
        panel.add(label);
        Button button = new Button("PLAY");
        panel.add(button);
        frame.add(panel);
        Button button1 = new Button("EXIT");
        panel.add(button1);
        panel.setLayout(new FlowLayout());
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent we) {
                System.exit(0);
                
            }
        });
        frame.setVisible(true);
    }

}

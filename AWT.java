import  java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWT extends Frame {


    public AWT(){
        setTitle("PAWANS's PARADISE");
        setSize(300,200);
        setBackground(Color.darkGray);
        setLayout(new FlowLayout());
        Label label = new Label("THIS IS AN EXPERIMENT");
        add(label);

        Button button = new Button("WELCOME");
        add(button);

        addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent we){
            System.exit(0);
        }
        });
    
    setVisible(true);
    }
    public static void main(String[] args) {
        new AWT();
    }
}
import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public static final int WIDTH = 1200;
    public static final int HEIGHT = 700;

    public Main(){
        this.setSize(WIDTH, HEIGHT);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        Container c = this.getContentPane();
        c.setLayout(new GridLayout(1, 1));
        SnowFlake snowFlake = new SnowFlake();
        c.add(snowFlake);
    }

    public static void main(String[] args) {
        Main main = new Main();
    }
}
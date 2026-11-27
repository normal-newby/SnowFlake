import javax.swing.*;
import java.awt.*;

public class SnowFlake extends JPanel {

    private int x, y, speed, numBranches, size;

    SnowFlake(){
        x = (int)(Math.random()*Main.WIDTH);
        y = (int)(Math.random() * Main.HEIGHT);
        speed = (int)(Math.random()*5);
        numBranches = 5+(int)(Math.random()*3);
        size = (int)(Math.random() * 100) + 100;
    }

    public void paintComponent(Graphics g) {
        drawSnowFlake(g, x, y, size);
    }

    public void drawSnowFlake(Graphics g, int x1, int y1, int size){

        if (size <= 5) return;

        double angle = 2*Math.PI/numBranches;

        for (int i = 0; i < numBranches; i++){
            // get new dimensions
            int x2 = x1 + (int)(Math.cos(angle*i)*size);
            int y2 = y1 - (int)(Math.sin(angle*i)*size);
            int newSize = (int)(size/3);

            //draw
            g.drawLine(x1, y1, x2, y2);

            //recurse
            drawSnowFlake(g, x2, y2, newSize);
        }
    }
}

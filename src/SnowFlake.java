import javax.swing.*;
import java.awt.*;

public class SnowFlake {

    private int y, speed, numBranches, size;
    private double x;
    private double spin, offset; // in radians
    private static double gustSpeed, gustAcceleration;

    private static final String[] colours = {
            "#FFFFFF", // snow white
            "#E0F7FF", // ice
            "#BAE6FD", // frost blue
            "#81D4FA", // light sky blue
            "#4FC3F7", // bright sky
            "#99F6E4", // mint ice
            "#A5B4FC", // periwinkle
            "#C4B5FD", // lavender
            "#F0ABFC", // soft orchid
            "#FBCFE8"  // blush pink
    };

    private Color colour;

    private static Color randomColour(){
        return Color.decode(colours[(int)(Math.random() * colours.length)]);
    }

    SnowFlake(){
        colour = randomColour();
        x = (int)(Math.random()*Main.WIDTH);
        speed = 1 + (int)(Math.random()*3);
        numBranches = 5+(int)(Math.random()*3);
        size = (int)(Math.random() * 50) + 50;
        spin = (0.005 + Math.random() * 0.02)
                * (Math.random() < 0.5 ? 1 : -1); //for forward vs backward
        offset = 0;
        y = -2*size;
    }

    public void move(){

        // y movement
        y += speed;
        if (y - 2*size > Main.HEIGHT){
            y = -2*size;
            x = (int)(Math.random() * Main.WIDTH);
            colour = randomColour();
        }

        // x movement
        x += gustSpeed;

        if (x - 2*size > Main.WIDTH) x = -2*size;
        else if (x + 2*size < 0) x = Main.WIDTH + 2*size;

        // spin
        offset += spin;
    }

    public static void addSpeed() {
        gustSpeed += gustAcceleration;
        gustAcceleration *= 0.95;
        gustSpeed *= 0.99;
    }

    public static void randomAcceleration(){
        gustAcceleration = ((Math.random() * 0.2) + 0.2) *
                (Math.random() > 0.5 ? 1 : -1); //forward vs backward
    }

    public void draw(Graphics g){
        g.setColor(colour);
        drawSnowFlake(g, (int)x, y, size);
    }

    private void drawSnowFlake(Graphics g, int x1, int y1, int size){

        if (size <= 5) return;

        double angle = 2*Math.PI/numBranches;

        for (int i = 0; i < numBranches; i++){
            // get new dimensions
            double offsetted = angle*i + offset;
            int x2 = x1 + (int)(Math.cos(offsetted)*size);
            int y2 = y1 - (int)(Math.sin(offsetted)*size);
            int newSize = (int)(size/3);

            //draw
            g.drawLine(x1, y1, x2, y2);

            //recurse
            drawSnowFlake(g, x2, y2, newSize);
        }
    }
}

import java.awt.*;
import java.awt.geom.AffineTransform;

public class Tree {

    private static final Color colour = Color.decode("#0B0F1E");

    // Defaults
    private static final int width = 36, height = 120;
    private static final int widthDelta = 4, heightDelta = 8, heightDelta2 = 12;
    private static final double leftAngle = 30, rightAngle = 39;
    private static final double resistanceConstant = 0.02;
    private double gustAcceleration, speed;

    public void draw(Graphics g, int panelHeight) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(colour);
        g2.translate(Main.WIDTH / 2, panelHeight);
        drawTree(g2, width, height);
        g2.dispose();
    }

    public void setAcceleration(double acceleration) {
        gustAcceleration = acceleration;
        speed = 0;
    }

    public void addSpeed() {
        speed += gustAcceleration;
        gustAcceleration *= 0.95;
        speed *= 0.99;
    }

    private void drawTree(Graphics2D g, int w, int h) {
        if (w <= 0 || h < 5) return;

        double sway = width * speed * resistanceConstant;

        g.fillRect(-w / 2, -h, w, h);

        AffineTransform saved = g.getTransform();
        g.translate(0, -h);
        AffineTransform top = g.getTransform();

        g.rotate(-Math.toRadians(leftAngle - sway));
        drawTree(g, w - widthDelta, h - heightDelta);

        g.setTransform(top);
        g.rotate(Math.toRadians(rightAngle + sway));
        drawTree(g, w - widthDelta, h - heightDelta2);

        g.setTransform(saved);
    }
}

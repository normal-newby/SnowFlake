import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Background extends JPanel implements ActionListener {

    private ArrayList<SnowFlake> snowflakes;
    private Tree tree;
    private Timer timer, windGustTimer, initialTimer;
    private static final int gustTimeRange = 4000, gustLower = 2000;

    Background(){
        setBackground(Color.decode("#243056"));

        snowflakes = new ArrayList<>();
        for (int i = 0; i < 15; i++) snowflakes.add(new SnowFlake());

        tree = new Tree();

        timer = new Timer(16, this);
        timer.start();

        int delay = gustLower + (int) (Math.random() * gustTimeRange);
        windGustTimer = new Timer(delay, this);
        windGustTimer.start();

        initialTimer = new Timer(4000, this);
        initialTimer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        tree.draw(g, this.getHeight());
        snowflakes.forEach(snowFlake -> {
            snowFlake.draw(g);
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
            SnowFlake.addSpeed();
            snowflakes.forEach(SnowFlake::move);
            tree.addSpeed();
            repaint();
        } else if (e.getSource() == windGustTimer){
            double acceleration = ((Math.random() * 0.2) + 0.2) *
                    (Math.random() > 0.5 ? 1 : -1); //forward vs backward
            SnowFlake.randomAcceleration(acceleration);
            tree.setAcceleration(acceleration);
            windGustTimer.setDelay(gustLower + (int)(Math.random() * gustTimeRange));
        } else if (e.getSource() == initialTimer) {
            for (int i = 0; i < 15; i++) snowflakes.add(new SnowFlake());
            initialTimer.stop();
        }
    }
}

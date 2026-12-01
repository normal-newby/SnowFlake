import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Background extends JPanel implements ActionListener {

    private ArrayList<SnowFlake> snowflakes;
    private Tree tree;
    private Timer timer, windGustTimer;
    private static final int gustTimeRange = 4000, gustLower = 2000;

    Background(){
        setBackground(Color.decode("#243056"));

        snowflakes = new ArrayList<>();
        for (int i = 0; i < 20; i++) snowflakes.add(new SnowFlake());

        tree = new Tree();

        timer = new Timer(16, this);
        timer.start();

        int delay = gustLower + (int) (Math.random() * gustTimeRange);
        windGustTimer = new Timer(delay, this);
        windGustTimer.start();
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
            repaint();
        } else if (e.getSource() == windGustTimer){
            SnowFlake.randomAcceleration();
            windGustTimer.setDelay(gustLower + (int)(Math.random() * gustTimeRange));
        }
    }
}

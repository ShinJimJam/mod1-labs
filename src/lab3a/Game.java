
package lab3a;

import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;

public class Game extends Canvas {

    // Array to hold three balls
    private Ball[] balls = new Ball[3];

    public static void main(String[] args) {
        new Game();
    }

    // Game constructor
    Game() {

        JFrame frame = new JFrame();

        // Create three balls
        balls[0] = new Ball(50, 50, 20, 20);
        balls[1] = new Ball(100, 100, 30, 30);
        balls[2] = new Ball(150, 150, 40, 40);

        this.setSize(400, 400);

        frame.add(this);
        frame.pack();

        // Create animation timer
        Timer t = new Timer();

        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

        // Stop timer when window closes
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });

        frame.setVisible(true);
    }

    // Move balls and refresh canvas
    public void draw() {

        for (Ball ball : balls) {
            ball.move();
        }

        this.repaint();
    }

    // Draw playing area and balls
    public void paint(Graphics g) {

        // Draw the playing area
        g.drawRect(0, 0, 300, 300);

        // Draw each ball
        for (Ball ball : balls) {
            g.drawOval(ball.x, ball.y, ball.w, ball.h);
        }

    }

}


package lab3a;

import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;

public class Game extends Canvas {

//Array to hold three balls
    private Ball[] balls = new Ball[3];

    public static void main(String[] args) {
        new Game();
    }

//Game constructor
    Game() {
        JFrame frame = new JFrame();
        
//Set the playing area dimensions        
        Ball.setWorld(300, 300);

//Create three balls
        balls[0] = new Ball(25, 50, 30, 20);
        balls[1] = new Ball(14, 100, 40, 30);
        balls[2] = new Ball(75, 150, 50, 40);

        this.setSize(400, 400);

        frame.add(this);
        frame.pack();

//Create animation timer
        Timer t = new Timer();

        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                draw();
            }
        };

        t.schedule(tt, 0, 50);

//Stop timer when window closes
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                t.cancel();
                tt.cancel();
            }
        });

        frame.setVisible(true);
    }

//Move balls and refresh canvas
    public void draw() {

        for (Ball ball : balls) {
            ball.move();
        }

        this.repaint();
    }

//Draw playing area and balls
    public void paint(Graphics g) {

//Draw the playing area
    	g.setColor(Color.RED);
        g.fillRect(0, 0, Ball.worldW, Ball.worldH);

//Draw each ball
        g.setColor(Color.BLUE);
        for (Ball ball : balls) {
            g.fillOval(ball.x, ball.y, ball.w, ball.h);
        }

    }

}

package lab5;

import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;

import java.util.ArrayList;

public class Game extends Canvas {

//stringArray to hold three balls    
    private ArrayList<Shape> shapes = new ArrayList<>();

    public static void main(String[] args) {	
        new Game();
    }

//Game constructor
    Game() {
        JFrame frame = new JFrame();
        
//Set the playing area dimensions        
        Shape.setWorld(300, 300);
        
// Create / add three different shapes to the stringArray
        shapes.add(new Shape(25, 50, 30, 20, 4, 4, ShapeType.Rectangle));
        shapes.add(new Shape(14, 100, 40, 30, 4, 4, ShapeType.Oval));
        shapes.add(new Shape(75, 150, 50, 40, 4, 4, ShapeType.RoundRectangle));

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

        for (Shape shape :shapes) {
            shape.move();
        }

        this.repaint();
    }

//Draw playing area and balls
    public void paint(Graphics g) {

//Draw the playing area
    	g.setColor(Color.MAGENTA);
        g.fillRect(0, 0, Shape.worldW, Shape.worldH);

// Draw each shape
        g.setColor(Color.BLUE);

        for (Shape shape : shapes) {

            if (shape.getShapeType() == ShapeType.Rectangle) {
                g.fillRect(shape.x, shape.y, shape.w, shape.h);

            } else if (shape.getShapeType() == ShapeType.ThreeDRectangle) {
                g.fill3DRect(shape.x, shape.y, shape.w, shape.h, true);

            } else if (shape.getShapeType() == ShapeType.RoundRectangle) {
                g.fillRoundRect(shape.x, shape.y, shape.w, shape.h, 20, 20);

            } else if (shape.getShapeType() == ShapeType.Oval) {
                g.fillOval(shape.x, shape.y, shape.w, shape.h);

            } else if (shape.getShapeType() == ShapeType.Arc) {
                g.drawArc(shape.x, shape.y, shape.w, shape.h, 0, 180);
            }
        }

    }

}

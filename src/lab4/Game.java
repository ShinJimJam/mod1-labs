package lab4;

import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;

public class Game extends Canvas {

//Array to hold three balls
    private Shape[] shapes = new Shape[3];

    public static void main(String[] args) {
    	
    	String name = "Alexander";
    	System.out.println(name.charAt(2));
    	System.out.println(name.toLowerCase());
    	System.out.println(name.toUpperCase());
    	
    	for (char letter : name.toCharArray()) {
    	    System.out.print(letter + "\t");
    	}

    	System.out.println();
    	System.out.println(name.startsWith("Alex"));
    	System.out.println(name.endsWith("der"));
    	System.out.println(name.indexOf('a'));
    	System.out.println(name.indexOf('z'));
    	String fullname = name + " Smith";
    	System.out.println(fullname);
    	
    	
        new Game();
    }

//Game constructor
    Game() {
        JFrame frame = new JFrame();
        
//Set the playing area dimensions        
        Shape.setWorld(300, 300);
        
// Create three different shapes
        shapes[0] = new Shape(25, 50, 30, 20, 4, 4, ShapeType.Rectangle);
        shapes[1] = new Shape(14, 100, 40, 30, 4, 4, ShapeType.Oval);
        shapes[2] = new Shape(75, 150, 50, 40, 4, 4, ShapeType.RoundRectangle);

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

        for (Shape ball :shapes) {
            ball.move();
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

package lab7;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class Program {

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(
                Color.RED,
                new Point(10, 20),
                10,
                5
        );

        Circle circle = new Circle(
                Color.BLUE,
                new Point(30, 40),
                5.0
        );

        Sphere sphere = new Sphere(
                Color.GREEN,
                new Point(50, 60),
                5.0
        );

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(rectangle);
        shapes.add(circle);
        shapes.add(sphere);

        for (Shape shape : shapes) {
            System.out.println(shape.getColour());
            System.out.println(shape.getPosition().x);
            System.out.println(shape.getPosition().y);
        }

        System.out.println(rectangle.getCharacteristics());
        System.out.println(circle.getCharacteristics());
        System.out.println(sphere.getCharacteristics());

    }
}
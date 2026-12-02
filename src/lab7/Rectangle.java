package lab7;

import java.awt.Color;
import java.awt.Point;

public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(Color colour, Point position, int width, int height) {
        super(colour, position);
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }

    @Override
    public String getCharacteristics() {
        return super.getCharacteristics()
                + ", Width: " + width
                + ", Height: " + height
                + ", Area: " + getArea();
    }
}

package lab5a;

public class Shape {

// Shared world dimensions
    public static int worldW;
    public static int worldH;
    
// Set the shared world dimensions    
    public static void setWorld(int w, int h) {
    	worldW = w;
    	worldH = h;
    }

// Individual ball properties
    public int x, y, w, h;
    private int dirX, dirY;
    private ShapeType shapeType;

// Constructor
    public Shape(int x, int y, int w, int h, int dirX, int dirY, ShapeType shapeType) {

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.dirX = dirX;
        this.dirY = dirY;
        this.shapeType = shapeType;
    } 
    
// Constructor with default direction
    public Shape(int x, int y, int w, int h) {

        this(x, y, w, h, 4, 4, ShapeType.Oval);

    }
    
    public ShapeType getShapeType() {
    	return shapeType;
    }
    
// Move the ball
    public void move() {

        x = x + dirX;
        y = y + dirY;

// Check left boundary
        if (x < 0) {
            x = 0;
            dirX = -dirX;
        }

// Check top boundary
        if (y < 0) {
            y = 0;
            dirY = -dirY;
        }

// Check right boundary
        if (x > Shape.worldW - w) {
            x = Shape.worldW - w;
            dirX = -dirX;
        }

// Check bottom boundary
        if (y > Shape.worldH - h) {
            y = Shape.worldH - h;
            dirY = -dirY;
        }

    }

}
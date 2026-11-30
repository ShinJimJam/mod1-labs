package lab3a;

public class Ball {

    public int x, y, w, h;

    private int dirX, dirY;

// Constructor
    public Ball(int x, int y, int w, int h, int dirX, int dirY) {

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        this.dirX = dirX;
        this.dirY = dirY;

    } 
    
// Constructor with default direction
    public Ball(int x, int y, int w, int h) {

        this(x, y, w, h, 1, 1);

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
        if (x > 300 - w) {
            x = 300 - w;
            dirX = -dirX;
        }

// Check bottom boundary
        if (y > 300 - h) {
            y = 300 - h;
            dirY = -dirY;
        }

    }

}
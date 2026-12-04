import java.awt.Color;
import java.awt.Graphics;

public class Puck {

    // Instance variables
    private double x, y, speedX, speedY;
    private int radius;
    private double mass;
    private Color outerColor, innerColor;

    // Constructor to initalize all the variables that each puck has
    public Puck(double x, double y, int radius, double mass) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.mass = mass;
        this.speedX = 0;
        this.speedY = 0;

        outerColor = new Color(220, 30, 30); // Red outer puck
        innerColor = new Color(160, 20, 20); // Darker inner ring
    }

    // Move the puck each frame
    public void move() {
        x += speedX;
        y += speedY;
    }

    // Draw the puck centered at (x, y)
    public void drawPuck(Graphics g) {
        int drawX = (int) (x - radius); //x is a double
        int drawY = (int) (y - radius); //y is a double

        // Outer circle
        g.setColor(outerColor);
        g.fillOval(drawX, drawY, 2*radius, 2*radius);

        // Black outline
        g.setColor(Color.BLACK);
        g.drawOval(drawX, drawY, 2*radius, 2*radius);
    }

    // Reset the puck to a starting position and stop its movement
    public void resetPosition(double startX, double startY) {
        x = startX;
        y = startY;
        speedX = 0;
        speedY = 0;
    }

}
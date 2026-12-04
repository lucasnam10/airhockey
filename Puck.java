import java.awt.Color;
import java.awt.Graphics;

public class Puck {

    // Instance variables
    private double x, y, speedX, speedY;
    private int radius;
    private double mass;
    private Color outerColor, innerColor;

    // Constructor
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

    // Move the puck each frame using its current velocity
    public void move() {
        x += speedX;
        y += speedY;
    }

    // Draw the puck centered at (x, y)
    public void drawPuck(Graphics g) {
        int drawX = (int) (x - radius);
        int drawY = (int) (y - radius);
        int diameter = radius * 2;

        // Outer circle
        g.setColor(outerColor);
        g.fillOval(drawX, drawY, diameter, diameter);

        // Black outline
        g.setColor(Color.BLACK);
        g.drawOval(drawX, drawY, diameter, diameter);
    }

    // Reset the puck to a starting position and stop its movement
    public void resetPosition(double startX, double startY) {
        x = startX;
        y = startY;
        speedX = 0;
        speedY = 0;
    }

    // Reverse horizontal direction when bouncing off left/right walls
    public void bounceX() {
        speedX = -speedX;
    }

    // Reverse vertical direction when bouncing off top/bottom walls
    public void bounceY() {
        speedY = -speedY;
    }

    // Getters and setters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getSpeedX() {
        return speedX;
    }

    public double getSpeedY() {
        return speedY;
    }

    public int getRadius() {
        return radius;
    }

    public double getMass() {
        return mass;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setSpeedX(double speedX) {
        this.speedX = speedX;
    }

    public void setSpeedY(double speedY) {
        this.speedY = speedY;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
}
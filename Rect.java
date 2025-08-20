public class Rect {
    // Private instance variables
    private double x, y;
    private double width, height;

    // Constructor
    public Rect(double xVal, double yVal, double w, double h) {
        x = xVal;
        y = yVal;
        width = w;
        height = h;
    }

    // Accessor methods
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // toString method for debugging
    public String toString() {
        return "Rect[x=" + x + ", y=" + y + ", width=" + width + ", height=" + height + "]";
    }

    // translate method
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    // resize method
    public void resize(double amount) {
        double centerX = x + width / 2;
        double centerY = y + height / 2;
        width = width * amount;
        height = height * amount;
        x = centerX - width / 2;
        y = centerY - height / 2;
    }

    // overlaps method
    public boolean overlaps(Rect r) {
        return x < r.getX() + r.getWidth() &&
               x + width > r.getX() &&
               y < r.getY() + r.getHeight() &&
               y + height > r.getY();
    }

    // contains method
    public boolean contains(double px, double py) {
        return px >= x && px <= x + width &&
               py >= y && py <= y + height;
    }

    // centre method
    public double[] centre() {
        double[] center = new double[2];
        center[0] = x + width / 2;
        center[1] = y + height / 2;
        return center;
    }

    // union method
    public Rect union(Rect r) {
        double newX = Math.min(x, r.getX());
        double newY = Math.min(y, r.getY());
        double newRight = Math.max(x + width, r.getX() + r.getWidth());
        double newBottom = Math.max(y + height, r.getY() + r.getHeight());
        double newWidth = newRight - newX;
        double newHeight = newBottom - newY;
        return new Rect(newX, newY, newWidth, newHeight);
    }
}

public class Point {

    private double x;
    private double y;

    // Default Constructor
    public Point() {
        x = 0;
        y = 0;
    }

    // Parameterized Constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Copy Constructor
    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Addition
    public Point add(Point p) {
        return new Point(x + p.x, y + p.y);
    }

    // Subtraction
    public Point subtract(Point p) {
        return new Point(x - p.x, y - p.y);
    }

    // Magnitude
    public double magnitude() {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    // Distance
    public double distance(Point p) {
        double dx = p.x - x;
        double dy = p.y - y;

        return Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
    }

    // toString
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // Display
    public void display(Point p) {

    System.out.println("---------- POINT ----------");
    System.out.println("Current Point : " + this);
    System.out.println("Other Point   : " + p);
    System.out.println("---------------------------");

    System.out.println("Addition      : " + add(p));
    System.out.println("Subtraction   : " + subtract(p));
    System.out.println("Magnitude     : " + magnitude());
    System.out.println("Distance      : " + distance(p));

    System.out.println("---------------------------");
}
}
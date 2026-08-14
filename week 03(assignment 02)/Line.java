public class Line {

    private Point p1;
    private Point p2;
    private static int objCount = 0;

    // Default Constructor
    public Line() {
        p1 = new Point();
        p2 = new Point();
        objCount++;
    }

    // Parameterized Constructor
    public Line(Point p1, Point p2) {
        this.p1 = new Point(p1);
        this.p2 = new Point(p2);
        objCount++;
    }

    // Copy Constructor
    public Line(Line l) {
        this.p1 = new Point(l.p1);
        this.p2 = new Point(l.p2);
        objCount++;
    }

    // Getters
    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    // Setters
    public void setP1(Point p1) {
        this.p1 = new Point(p1);
    }

    public void setP2(Point p2) {
        this.p2 = new Point(p2);
    }

    // Slope
    public double slope() {
        return (p2.getY() - p1.getY()) /
               (p2.getX() - p1.getX());
    }

    // Length
    public double length() {
        return p1.distance(p2);
    }

    // Midpoint
    public String midpoint() {
        double x = (p1.getX() + p2.getX()) / 2;
        double y = (p1.getY() + p2.getY()) / 2;

        return "(" + x + ", " + y + ")";
    }

    // Point-Slope Form
    public String pointSlope() {
        return "y - " + p1.getY() +
               " = " + slope() +
               "(x - " + p1.getX() + ")";
    }

    // Intersection
    public Point intersection(Line l) {

        double m1 = slope();
        double m2 = l.slope();

        double x = (l.p1.getY() - p1.getY()
                + m1 * p1.getX()
                - m2 * l.p1.getX())
                / (m1 - m2);

        double y = p1.getY() +
                   m1 * (x - p1.getX());

        return new Point(x, y);
    }

    // Object Count
    public static int getObjCount() {
        return objCount;
    }

    // toString
    public String toString() {
        return "[" + p1 + " ---- " + p2 + "]";
    }

    // Display
    public void display(Line l) {

    System.out.println("---------- LINE -----------");
    System.out.println("Current Line  : " + this);
    System.out.println("Other Line    : " + l);
    System.out.println("---------------------------");

    System.out.println("Slope         : " + slope());
    System.out.println("Length        : " + length());
    System.out.println("Midpoint      : " + midpoint());
    System.out.println("Point-Slope   : " + pointSlope());
    System.out.println("Intersection  : " + intersection(l));

    System.out.println("---------------------------");
}
}
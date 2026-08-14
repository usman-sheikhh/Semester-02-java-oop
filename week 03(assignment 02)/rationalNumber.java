public class rationalNumber {

    private int numerator;
    private int denominator;
    private static int objCount = 0;

    // Default Constructor
    public rationalNumber() {
        numerator = 0;
        denominator = 1;
        objCount++;
    }

    // Parameterized Constructor
    public rationalNumber(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
        objCount++;
    }

    // Copy Constructor
    public rationalNumber(rationalNumber r) {
        this.numerator = r.numerator;
        this.denominator = r.denominator;
        objCount++;
    }

    // Getters
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // Setters
    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    // Addition
    public rationalNumber add(rationalNumber r) {

        int n = numerator * r.denominator
                + r.numerator * denominator;

        int d = denominator * r.denominator;

        return new rationalNumber(n, d);
    }

    // Subtraction
    public rationalNumber subtract(rationalNumber r) {

        int n = numerator * r.denominator
                - r.numerator * denominator;

        int d = denominator * r.denominator;

        return new rationalNumber(n, d);
    }

    // Multiplication
    public rationalNumber multiply(rationalNumber r) {

        return new rationalNumber(
                numerator * r.numerator,
                denominator * r.denominator
        );
    }

    // Division
    public rationalNumber divide(rationalNumber r) {

        return new rationalNumber(
                numerator * r.denominator,
                denominator * r.numerator
        );
    }

    // Unique Function
    public double toDecimal() {
        return (double) numerator / denominator;
    }

    // Object Count
    public static int getObjCount() {
        return objCount;
    }

    // toString
    public String toString() {
        return numerator + "/" + denominator;
    }

    // Display
    public void display(rationalNumber r) {

    System.out.println("\n----- RATIONAL NUMBER -----");
    System.out.println("First Number  : " + this);
    System.out.println("Other Number  : " + r);
    System.out.println("---------------------------");

    System.out.println("Addition      : " + add(r));
    System.out.println("Subtraction   : " + subtract(r));
    System.out.println("Multiplication : " + multiply(r));
    System.out.println("Division      : " + divide(r));
    System.out.println("Decimal       : " + toDecimal());

    System.out.println("---------------------------");
}
}
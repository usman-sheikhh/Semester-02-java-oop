public class complexNumber {

    private double real;
    private double imaginary;

    // Default Constructor
    public complexNumber() {
        real = 0;
        imaginary = 0;
    }

    // Parameterized Constructor
    public complexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Copy Constructor
    public complexNumber(complexNumber c) {
        this.real = c.real;
        this.imaginary = c.imaginary;
    }

    // Getters
    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    // Setters
    public void setReal(double real) {
        this.real = real;
    }

    public void setImaginary(double imaginary) {
        this.imaginary = imaginary;
    }

    // Addition
    public complexNumber add(complexNumber c) {
        return new complexNumber(
                real + c.real,
                imaginary + c.imaginary
        );
    }

    // Subtraction
    public complexNumber subtract(complexNumber c) {
        return new complexNumber(
                real - c.real,
                imaginary - c.imaginary
        );
    }

    // Magnitude
    public double magnitude() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    // toString
    public String toString() {
        return real + " + " + imaginary + "i";
    }

    // Display
    public void display(complexNumber c) {

    System.out.println("----- COMPLEX NUMBER ------");
    System.out.println("First Number  : " + this);
    System.out.println("Other Number  : " + c);
    System.out.println("---------------------------");

    System.out.println("Addition      : " + add(c));
    System.out.println("Subtraction   : " + subtract(c));
    System.out.println("Magnitude     : " + magnitude());

    System.out.println("---------------------------");
}
}
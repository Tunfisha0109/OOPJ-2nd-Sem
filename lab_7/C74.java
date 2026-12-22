// Define class for Complex number with real and imaginary as data members. Create its 
// constructor, overload the constructors. Also define addition method to add two Complex
// objects.

public class C74 {
    private double real;
    private double imaginary;

    // 1. Default constructor: 0 + 0i
    public C74() {
        this(0.0, 0.0);
    }

    // 2. Constructor for a purely real number: real + 0i
    public C74(double real) {
        this(real, 0.0);
    }

    // 3. Parameterized constructor: real + imaginary*i
    public C74(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // 4. Copy constructor: clones another C74 object
    public C74(C74 other) {
        this(other.real, other.imaginary);
    }

    // Adds this C74 number with another and returns a new C74 object
    public C74 add(C74 other) {
        return new C74(this.real + other.real, this.imaginary + other.imaginary);
    }

    // Optional static helper to add two C74 objects directly
    public static C74 add(C74 a, C74 b) {
        return new C74(a.real + b.real, a.imaginary + b.imaginary);
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }

    @Override
    public String toString() {
        if (imaginary >= 0) {
            return real + " + " + imaginary + "i";
        }
        return real + " - " + Math.abs(imaginary) + "i";
    }

    public static void main(String[] args) {
        C74 c1 = new C74(3.5, 2.5);
        C74 c2 = new C74(1.5, -4.0);
        C74 c3 = new C74(5.0);
        C74 c4 = new C74();
        C74 c5 = new C74(c1);

        C74 sum = c1.add(c2);

        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c3 = " + c3);
        System.out.println("c4 = " + c4);
        System.out.println("c5 = " + c5);
        System.out.println("c1 + c2 = " + sum);
        System.out.println("Static add(c1, c3) = " + C74.add(c1, c3));
    }
}

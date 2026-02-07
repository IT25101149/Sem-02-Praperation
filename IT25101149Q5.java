class Calculator {

    // Method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Method to find square of a number
    public static int square(int a) {
        return a * a;
    }
}

public class TQ5 {

    public static void main(String[] args) {

        Calculator cal = new Calculator();

        int exp1 = cal.add(
                        cal.multiply(3, 4),
                        cal.multiply(5, 7)
                     );

        int exp2 = cal.add(
                        cal.square(cal.add(4, 7)),
                        cal.square(cal.add(8, 3))
                     );

        System.out.println("Result of (3 * 4 + 5 * 7) = " + exp1);
        System.out.println("Result of (4 + 7)² + (8 + 3)² = " + exp2);
    }
}

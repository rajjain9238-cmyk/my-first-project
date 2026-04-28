import java.util.Scanner;

public class Calculator {
    
    // Addition method
    static int add(int a, int b) {
        return a + b;
    }

    // Subtraction method
    static int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication method
    static int multiply(int a, int b) {
        return a * b;
    }

    // Division method
    static int divide(int a, int b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Cannot divide by zero");
            return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Addition = " + add(a, b));
        System.out.println("Subtraction = " + subtract(a, b));
        System.out.println("Multiplication = " + multiply(a, b));
        System.out.println("Division = " + divide(a, b));
    }
}
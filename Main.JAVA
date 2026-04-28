import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double radius, length, breadth, side, base, height;

        System.out.print("Enter radius: ");
        radius = sc.nextDouble();
        System.out.println("Area of Circle = " + (3.14 * radius * radius));

        System.out.print("Enter length: ");
        length = sc.nextDouble();

        System.out.print("Enter breadth: ");
        breadth = sc.nextDouble();
        System.out.println("Area of Rectangle = " + (length * breadth));

        System.out.print("Enter side: ");
        side = sc.nextDouble();
        System.out.println("Area of Square = " + (side * side));

        System.out.print("Enter base: ");
        base = sc.nextDouble();

        System.out.print("Enter height: ");
        height = sc.nextDouble();
        System.out.println("Area of Triangle = " + (0.5 * base * height));

        sc.close();
    }
}
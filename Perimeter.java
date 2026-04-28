import java.util.Scanner;

public class Perimeter
{
 public static void main(String[] args)
 {
 Scanner sc = new Scanner(System.in);
 
 double side, a, b, c, radius, length, breadth;
 
 System.out.print("Enter side of square: ");
 side = sc.nextDouble();
 System.out.println("Perimeter of Square = " + (4 * side));
 
 System.out.print("Enter three sides of triangle: ");
 a = sc.nextDouble();
 b = sc.nextDouble();
 c = sc.nextDouble();
 System.out.println("Perimeter of Triangle = " + (a + b + c));
 System.out.print("Enter radius of circle: ");
 
 radius = sc.nextDouble();
 System.out.println("Perimeter of Circle = " + (2 * 3.14 * radius));

System.out.print("Enter length: ");
 length = sc.nextDouble();
 System.out.print("Enter breadth: ");
 breadth = sc.nextDouble();
 System.out.println("Perimeter of Recgangle = " + (2 * (length + breadth)));
sc.close();
 }
}

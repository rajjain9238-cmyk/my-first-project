import java.util.Scanner;
class FtoC
{
    public static void main(String[]args) 
{
    Scanner sc = new Scanner(System.in);
    Double F,C;
    System.out.print("enter Fahrenhit");
    F = sc.nextDouble();
    
    C = (F - 32 ) * 5 / 9;
    System.out.println("Celsius = "+ C);
}
}
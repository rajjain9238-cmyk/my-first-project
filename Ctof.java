import java.util.Scanner;
class Ctof
{
    public static void main(String[]args) 
{
    Scanner sc = new Scanner(System.in);
    Double C,f;
    System.out.print("enter Celsius");
    C = sc.nextDouble();
    
    f = (C*9/5)+32;
    System.out.println("Fahrenhit="+ f);
}
}
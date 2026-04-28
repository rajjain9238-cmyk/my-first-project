import java.util.Scanner;
class Mainsimple
{
    public static void main(String[]args)
{
    Scanner sc = new Scanner(System.in);
    Double p,r,t,si;
    
System.out.print("enter of Principal ");
p = sc.nextDouble();

System.out.print("enter of Rate");
r = sc.nextDouble();

System.out.print("enter of Time");
t = sc.nextDouble();

si = ( p * r * t) / 100;
 System.out.println("simple intrest =" + si );
}
}
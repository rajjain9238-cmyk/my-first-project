import java.util.Scanner;
class Maincompound
{
    public static void main(String[]args)
{
    Scanner sc = new Scanner(System.in);
    Double p,r,t,amt,ci;
    
System.out.print("enter of Principal ");
p = sc.nextDouble();

System.out.print("enter of Rate");
r = sc.nextDouble();

System.out.print("enter of Time");
t = sc.nextDouble();

amt = p * Math.pow(( 1 + r/100) , t);
ci = amt - p;
 System.out.println("compound intrest =" + ci );
}
}
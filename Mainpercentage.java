 import java.util.Scanner;
 class Mainpercentage
 {
 public static void main(String[]args)
 {
     Scanner sc =new Scanner(System.in);
     double n,result;
  System.out.print("enter Number:");
  n= sc.nextDouble();
   result = n * 350/ 100;
   
   System.out.println("350 % = " + result);
   sc.close();
 }
 }
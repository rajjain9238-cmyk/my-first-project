import java.util.Scanner;
class Age
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int birth,current,age;

        System.out.print("Enter Birth Year: ");
        birth=sc.nextInt();

        System.out.print("Enter Current Year: ");
        current=sc.nextInt();

        age=current-birth;

        System.out.println("Your Age = " + age);
    }
}
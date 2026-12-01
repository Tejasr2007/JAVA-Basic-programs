import java.util.Scanner;
public class Remainder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b , Remainder ;

        System.out.println("Enter the first number :");
        a = sc.nextInt();

        System.out.println("enter the second number : ");
        b=sc.nextInt();

        Remainder = a % b ;

        System.out.println("Remainder : " + Remainder);
    }
    
}


import java.util.Scanner;

class MiddleValue {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter three different numbers: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        if ((a > b && a < c) || (a < b && a > c)) {
            System.out.println("Middle Value: " + a);
        } else if ((b > a && b < c) || (b < a && b > c)) {
            System.out.println("Middle Value: " + b);
        } else {
            System.out.println("Middle Value: " + c);
        }
    }
}



import java.util.Scanner;

class DigitCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        num = Math.abs(num);

        if (num >= 10 && num <= 99) {
            System.out.println("Two Digit Number");
        } else if (num >= 100 && num <= 999) {
            System.out.println("Three Digit Number");
        } else if (num > 999) {
            System.out.println("More Than Three Digit Number");
        } else {
            System.out.println("One Digit Number");
        }
    }
}

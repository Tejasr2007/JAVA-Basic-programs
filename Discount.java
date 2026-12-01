import java.util.Scanner;

public class Discount{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price , Discount , DiscountAmount , finalBill;
        System.out.println("enter the product price : ");
        price = sc.nextDouble();
        System.out.println("enter the discount price : ");
        Discount = sc.nextDouble();
        DiscountAmount = (price * Discount)/100;
        finalBill = price - DiscountAmount;
        System.out.println("DiscountAmount :" +DiscountAmount);
        System.out.println("FinalBill :" +finalBill);

    }
}
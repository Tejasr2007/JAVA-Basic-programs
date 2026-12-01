import java.util.Scanner;
public class TotalPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quantity;
        double price , total ;

        System.out.println("Enter the quantity :");
        quantity = sc.nextInt();
        System.out.println("enter the unit price : ");
        price = sc.nextDouble();

        total = quantity * price;

        System.out.println("Total price :" +total);
    }
    
}

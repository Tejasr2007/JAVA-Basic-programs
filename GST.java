import java.util.Scanner;
public class GST {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price , gst , gstamount , finalamount ;

        System.out.println("enter the price :");
        price = sc.nextInt();

        System.out.println("enter the GST :");
        gst = sc.nextInt();

        gstamount = (price * gst)/100;
        finalamount = price + gstamount ;

        System.out.println("GST amount :" + gstamount);
        System.out.println("final amount :" + finalamount);
    }
    
}

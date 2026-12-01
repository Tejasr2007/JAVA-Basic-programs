import java.util.Scanner;

public class ConvertDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int years , days , weeks , remainingdays;
        System.out.println("enter the total days :");
        days = sc.nextInt();
        years = days/365;
        days = days % 365;
        weeks = days/7;
        remainingdays = days % 7;

        System.out.println("Years :" +years);
        System.out.println("weeks : " +weeks);
        System.out.println("ReaminingDays : " +remainingdays);
    }
    
}

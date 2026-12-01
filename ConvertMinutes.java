import java.util.Scanner;
public class ConvertMinutes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minutes , hours , remaining;

        System.out.println("enter the minutes :");
        minutes = sc.nextInt();

        hours = minutes/60;
        remaining = minutes%60;

        System.out.println("hours : " +hours);
        System.out.println("remaining minutes : " +remaining);

    }
    
}

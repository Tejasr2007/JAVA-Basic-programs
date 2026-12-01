import java.util.Scanner;

public class Percentage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1,m2,m3,m4,m5,total;
        double Percentage;

        System.out.println(" enter the 5 subject marks :");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt(); 
        m5 = sc.nextInt();

        total = m1+m2+m3+m4+m5;
        Percentage= (total/500.0)*100;

        System.out.println("Total marks :" +total);
        System.out.println("percentage : " + Percentage);

    }
    
}

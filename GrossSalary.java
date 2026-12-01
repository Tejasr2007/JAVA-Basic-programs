import java.util.Scanner;

public class GrossSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double basic , hrs , da , gross;

        System.out.println("enter the basic salary : ");
        basic = sc.nextDouble();

        System.out.println("enter the HRS : ");
        hrs = sc.nextDouble();

        System.out.println("enter DA : ");
        da = sc.nextDouble();

        gross = basic + hrs + da ;

        System.out.println("Gross salary : " + gross);
    }
    
}

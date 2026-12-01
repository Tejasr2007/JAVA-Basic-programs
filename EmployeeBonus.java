
import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salary, bonus, total;
        int years;

        System.out.print("Enter salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter experience years: ");
        years = sc.nextInt();

        if (salary < 0 || years < 0) {
            System.out.println("Invalid Input");
        } else if (years >= 10) {
            bonus = salary * 20 / 100;
            total = salary + bonus;
            System.out.println("Bonus: " + bonus);
            System.out.println("Total Salary: " + total);
        } else if (years >= 5) {
            bonus = salary * 10 / 100;
            total = salary + bonus;
            System.out.println("Bonus: " + bonus);
            System.out.println("Total Salary: " + total);
        } else if (years >= 2) {
            bonus = salary * 5 / 100;
            total = salary + bonus;
            System.out.println("Bonus: " + bonus);
            System.out.println("Total Salary: " + total);
        } else {
            System.out.println("No Bonus");
            System.out.println("Total Salary: " + salary);
        }
    }
}

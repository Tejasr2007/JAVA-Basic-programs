
import java.util.Scanner;

class ExamEligibility {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double attendance;

        System.out.print("Enter attendance percentage: ");
        attendance = sc.nextDouble();

        if (attendance >= 75 && attendance <= 100) {
            System.out.println("Eligible for Exam");
        } else if (attendance >= 0 && attendance < 75) {
            System.out.println("Not Eligible for Exam");
        } else {
            System.out.println("Invalid Attendance");
        }
    }
}

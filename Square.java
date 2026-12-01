import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int side , perimeter;
        System.out.println("enter the side :");
        side = sc.nextInt();

        perimeter = 4 * side;

        System.out.println("perimeter :" +perimeter);
    }
    
}

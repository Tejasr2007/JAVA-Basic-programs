import java.util.Scanner;

public class Cube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int side , volume;
        
        System.out.println("enter the side : ");
        side = sc.nextInt();

        volume = side * side * side ;

        System.out.println("volume : " +volume);
    }
    
}

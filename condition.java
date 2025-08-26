import java.util.Scanner;

public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of x: ");
        int x = sc.nextInt();

        System.out.print("Enter the value of y: ");
        int y = sc.nextInt();

        if (x == y) {
            System.out.println("x and y are equal");
        } else {
            System.out.println("x and y are not equal");
        }

        sc.close(); // good practice
    }
}

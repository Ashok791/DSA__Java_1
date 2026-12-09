package if__else;
 import java.util.Scanner;
public class IsInteger {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        double n = sc.nextDouble();
        int x = (int)n;
        if (n-x > 0) System.out.println("not integer");
        else System.out.println("integer");
    }
}

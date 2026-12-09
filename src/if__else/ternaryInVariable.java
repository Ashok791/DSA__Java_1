package if__else;
import java.util.Scanner;
public class ternaryInVariable {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int n = sc.nextInt();

        int ashok = (n>=0) ? 100: 0;
        System.out.println(ashok);
    }
}
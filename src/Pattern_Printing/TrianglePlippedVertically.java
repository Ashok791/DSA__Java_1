package Pattern_Printing;
import java.util.Scanner;
public class TrianglePlippedVertically {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) { // space
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) { // stars
                System.out.print("* "); // (j+" "); for number
            }
            System.out.println();
        }

    }
}
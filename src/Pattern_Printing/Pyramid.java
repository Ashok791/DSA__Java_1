package Pattern_Printing;
import java.util.Scanner;
public class Pyramid {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nsp = n-1, nst = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= nsp; j++) { // space
                System.out.print("  " + " ");
            }
            for (int j = 1; j <= nst; j++) { // stars
                System.out.print("*" + " "); // (j+" "); for number
            }
            nsp--;
            nst +=2;
            System.out.println();
        }
    }
}



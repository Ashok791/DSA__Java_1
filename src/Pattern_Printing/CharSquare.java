package Pattern_Printing;

import java.util.Scanner;
import java.util.Scanner;
public class CharSquare {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char) (i + 96) + " ");
                // System.out.print((char) (j+64) + " ");  // j+96) // i+64
            }
            System.out.println();

        }
    }

}
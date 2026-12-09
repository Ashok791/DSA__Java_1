package if__else;
import java.util.Scanner;
public class GreatestOfThree {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println(" 1 st no : ");
        int a = sc.nextInt();
        System.out.println(" 2nd no :");
        int b = sc.nextInt();
        System.out.println(" 3rd no : ");
        int c = sc.nextInt();

//        if (a >= b && a >= c) System.out.println(a);
//       else if (b >= a && b >= c) System.out.println(b);
//       else  System.out.println(c);
        // nested IF-ILSE

        if (a >= b) {
            if (a >= c) System.out.println(a);
        } else {
            if (b >= c) System.out.println(b);
            else System.out.println(c);
        }
    }
}

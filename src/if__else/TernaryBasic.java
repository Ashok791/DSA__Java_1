package if__else;
import java.util.Scanner;
public class TernaryBasic {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int n = sc.nextInt();

//        if(n%2 == 0) System.out.println("even");
//        else System.out.println("odd");
        // condition ?
        System.out.println((n%2==0) ? "Even" : "Odd");

    }
}

package While_loop;
import java.util.Scanner;
public class ReversNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number:");
        int n = sc.nextInt();
        // if(n<0) n = -n;

        int r = 0;
        while (n != 0) {
            r *= 10;
            r += (n % 10);
            r /= 10;
        }
        System.out.println(r);
    }

}
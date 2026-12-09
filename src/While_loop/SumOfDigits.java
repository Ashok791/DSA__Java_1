package While_loop;
import java.util.Scanner;
public class SumOfDigits {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<0) n = -n;
        int sum = 0;
        while (n != 0) {
            sum += (n % 10);
            n /= 10;
        }
        System.out.println(sum);
    }
    }

package if__else;
import java.util.Scanner;
public class FourDigitNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int  n = sc.nextInt();
//        if(n > 999 && n < 10000)
//            System.out.println(" 4 digit Number:");
//        else System.out.println(" not a 4 digit numer");
        if( n%5 ==0 || n%3 == 0)
            System.out.println("Divisible by 5 or 3");
        else
            System.out.println("Not Divisible by 5 or 3");
    }
}

package if__else;
import java.util.Scanner;
public class StudentsCode {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int a = sc.nextInt();

        if(a%3 == 0 && a%5 == 0) {
            System.out.println(" Ashok");
        } else if (a % 3 == 0) {
            System.out.println("pawan");
        } else if (a % 5 == 0) {
            System.out.println("neeraj");
        }else {
            System.out.println("vishal");
        }
    }
}

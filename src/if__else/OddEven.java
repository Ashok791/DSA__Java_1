package if__else;
 import java.util.Scanner;
public class OddEven {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();
        if (n %2 == 0  ) {
            System.out.println("even number");
        }
        else{
            System.out.println("odd number ");
        }

    }
}

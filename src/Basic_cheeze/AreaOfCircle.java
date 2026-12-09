package Basic_cheeze;
import java.util.Scanner;

public class AreaOfCircle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter Radius :");
        double r = sc.nextInt();
        double a = 3.14 * r * r;
        System.out.println("Area is:");
        System.out.println(a);
    }
}

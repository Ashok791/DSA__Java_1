package While_loop;
import java.util.Scanner;
public class Pawer {
    static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int pow = 1;
            for(int i = 1; i<=b; i++){
                pow *= a;
        }
        System.out.println(a+" raise to the power "+b+" is "+pow);
    }
}

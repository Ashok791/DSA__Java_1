package Methods;
import java.util.Scanner; // Required import statement
public class BuiltIn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(Math.max(Math.max(a, b),c));

        // math vale
       // System.out.println(Math.sqrt(64));
       // System.out.println(Math.cbrt(125));
       // System.out.println(Math.abs(64));
      //  System.out.println(Math.floor(6.8)); // floor is greatest integer
       // System.out.println(Math.ceil(3.0001));
      //  System.out.println(Math.min(6 , 4.123));
       // System.out.println(Math.max(6.234, 6.43));
       // System.out.println(Math.pow(2,6));


        // SAWAL -- 3 number ka max
    }
}

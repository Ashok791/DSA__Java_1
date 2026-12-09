package Loop_s;
import java.util.Scanner;
public class Composite {
    static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
      boolean flag = true; // true means prime

        for( int i=2; i<=n-1; i++){
            if(i%2==0){
                flag = false;
                //  System.out.println("composite number");
                break;
            }

        }
        if (n == 1) System.out.println("Neither prime or not composite");
       else if(flag== false) System.out.println("composite number");
        else System.out.println("prime number");


    }
}

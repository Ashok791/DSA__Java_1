package While_loop;
 import java.util.Scanner;
public class CountDigits {
    static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if(n==0) n=7;
        int count = 0;
        while(n !=0){
            n /=10;
            count ++;
        }
        System.out.println(count);
    }
}

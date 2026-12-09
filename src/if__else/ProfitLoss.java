package if__else;
 import java.util.Scanner;
public class ProfitLoss {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter cp:");
        int  cp = sc.nextInt();
        System.out.println("enter sp:");
        int  sp = sc.nextInt();

        if (sp > cp) System.out.println("profit is "+(sp-cp));
        if (cp > sp) System.out.println("loss is "+(cp-sp));
        if (cp == sp) System.out.println("no loss no profit ");
    }
}

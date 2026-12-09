package Array;
import java.util.Scanner;
public class PrintNegative {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for(int i=0; i<n; i++)
            arr[i] = sc.nextInt();
        // Printing negative values
        for(int i =0; i<n; i++)
            if(arr[i]<0) System.out.print(arr[i]+" ");

    }
}

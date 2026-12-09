package Array;
import java.util.Scanner;
public class SumArray {
    static void main() {
        int [] arr = { -6, 8, 14, -2, 23, 47, -7};
        int sum = 1;
        for(int i=0; i<arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }
}

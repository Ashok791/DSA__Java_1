package Array;

import java.util.Scanner;

public class MaxElement {
    static void main() {
        int [] arr = {-6,8, 14, -2, 23, 47, 4, 3, 10};
         int min = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]< min) min = arr[i];
        }
        System.out.println(min);
    }

    public static class OutputInputArray {
        static void main() {
            Scanner sc = new Scanner (System.in);
    //        int[] arr = {3, 4,67, -27, 45, -99};
    //       // System.out.println(arr.length);
    //        int n = arr.length; // index -0 to n-1
    //        for(int i=0; i<n;i++){
    //            System.out.print(arr[i]+" ");
            int[] ashok = new int[7];
            // default
    //        for(int i=0; i<7; i++){
    //            System.out.print(ashok[i]+" ");
    //    }
            // input
            for(int i=0; i<7; i++){
                ashok[i] = sc.nextInt();
            }
            // print
            for(int i=0; i<7; i++){
                System.out.print(2*ashok[i]+" ");

            }

            }
    }
}

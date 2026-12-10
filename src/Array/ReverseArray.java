package Array;

public class ReverseArray {
    static void main() {
        int [] arr = { 3,19,45,78,59, 49,70,86};
        int n = arr.length;
//        for(int i=0;i<n/2;i++){
//            //swap arr[i] and arr[n-1-i]
//            int temp = arr[i];
//            arr[i] = arr[n-1-i];
//            arr[n-1-i] = temp;
//        }
        int i = 0, j =n-1; // i=2, j=5;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int ele : arr) System.out.print(ele+" ");
    }
}

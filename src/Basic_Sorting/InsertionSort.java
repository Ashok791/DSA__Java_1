package Basic_Sorting;

public class InsertionSort {
    static void main() {
        int [] arr = { 3,4,6,2,3,8,0,6,8,9,5,4,3,1,7};
        for(int i= 0; i<arr.length; i++){
            int j=i;
            while(j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j]= arr[j-1];
                arr[j-1]= temp;
                j--;
            }
        }
        for(int ele: arr) System.out.print(ele+" ");
    }
}

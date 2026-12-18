package Basic_Sorting;

public class BubbleSort {
    static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();

    }

    static void main() {
        int[] arr = {5, -2, 6, 7, 2, 0, 7, 2};
        int n = arr.length;
        print(arr);
        // selection sort
        for(int i=0; i<n-1; i++){
            int min = Integer.MAX_VALUE;
            int mindex = -1;
            for(int j=i; j<n; j++){
                if(arr[j]<min){
                    min = arr[j];
                    mindex= j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[mindex];
            arr[mindex] = temp;
        }
        print(arr);
    }
}


        //bubble sort
//        for(int j=0; j<n-1; j++){
//        for(int i = 0; i<n-1; i++) {
//            if (arr[i] > arr[i + 1]) {
//                int temp = arr[i];
//                arr[i] = arr[i + 1];
//                arr[i + 1] = temp;
//            }
//         }
//        }
        // optimized
//        for(int i=0; i<n-1; i++){
//            boolean isSorted = true;
//            for(int j = 0; j<n-1; j++) {
//                if (arr[j] > arr[i + 1]) {
//                    isSorted = false;
//                    break;
//                }
//           }
//           if(isSorted == true) break;
//            for(int j=0; j<n-1; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }
//        print(arr);
//    }
//}

package Array;

public class TwoSum {
    static void main() {
        System.out.println("Two sum");
    }
         public static boolean twoSum(int arr[], int target) {
                // code here
                int n = arr.length;
                for(int i=0; i<n; i++){
                    for(int j=i+1; j<n; j++){
                        if(arr[i]+arr[i]==target)
                            return true;
                    }
                }
                return false;
            }
        }



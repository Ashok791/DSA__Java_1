package Array;

public class SearchArray {
    static void main() {
        int[]arr = {23, 24, 25, 67 , 53,65, 12};
        int target = 24;
        boolean flag = false;
        for(int i=0; i<arr.length; i++){
            if (arr[i]==target){
                flag = true;
                break;
            }
        }
        if(flag) System.out.println("target existing");
        else System.out.println("target missing in array");
    }
}

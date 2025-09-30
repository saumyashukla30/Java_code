// find the minimum difference between two elements
import java.util.Arrays;

class MinimumAbsolute {
    public static void main(String[] args) {
        int[] arr={1,5,3,19,18,25};
        Arrays.sort(arr);
        int minDifference=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            minDifference=Math.min(minDifference,arr[i]-arr[i-1]);
        }
        System.out.println(minDifference);
    }
}

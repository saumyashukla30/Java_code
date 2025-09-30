// compute average of array elements
import java.util.*;
class ComputeAverage {
    public static void main(String[] args) {
        int[]arr={2,3,4,5,6,7,8,9};
        int sum=0;
        for(int num:arr) sum+=num;
        System.out.println(sum/arr.length);
    }
}

// Replace each element with its next greatest element on the right side
import java.util.Arrays;

class REplaceNext {
    public static void main(String[] args) {
        int[] arr={16,17,4,3,5,2};
        int max=-1;
        for(int i=arr.length-1;i>=0;i++){
            int temp=arr[i];
            arr[i]=max;
            max=Math.max(max,temp);

        }
        System.out.println(Arrays.toString(arr));
    }
}

// Replace negative number with 0

import java.util.Arrays;

class ReplaceNegative {
    public static void main(String[] args) {
         int[] arr={-1,2,5,7,-2,8};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0) arr[i]=0;
        }
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}

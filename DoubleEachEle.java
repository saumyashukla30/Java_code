
import java.util.Arrays;
class DoubleEachEle {
    public static void main(String[] args) {
        
    
    int[] arr={1,2,3};
    for(int i=0;i<arr.length;i++){
        arr[i]*=2;
    }
    System.out.println(Arrays.toString(arr));
}
}
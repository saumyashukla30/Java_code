// find the smallest with maximum array
import java.util.Arrays;
class Smallest {
    public static void main(String[] args) {
        int arr[]={7,3,8,7,10};
        int k=4;
        Arrays.sort(arr);
        System.out.println(arr[k-1]);
    }
}

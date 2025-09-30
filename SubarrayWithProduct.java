
// Find subarray with maximum product
import java.util.*;

class SubarrayWithProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int Sizearr = sc.nextInt();
        int arr[] = new int[Sizearr];
        System.out.println("Enter the elements of array");

        for (int i = 0; i < Sizearr; i++) {
            arr[i] = sc.nextInt();
        }
        int currMax = arr[0];
        int currMin = arr[0];
        int maxProduct = arr[0];
        int minProduct=arr[0];
        for (int i = 1; i < arr.length; i++) {
            int num = arr[i];
            if (num < 0) {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;

            }
            currMax = Math.max(num, currMin * num);
            currMin = Math.min(num, currMin * num);
            maxProduct = Math.max(maxProduct, currMax);
            minProduct=Math.min(minProduct,currMin);

        }
        System.out.println("The maximum product of subarray is " + maxProduct);
        System.out.println("The minimum element product of the array is: "+minProduct);
    }
}

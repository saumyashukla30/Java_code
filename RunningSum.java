// calculate the running sum of a one-dimensional array.
import java.util.Arrays;
import java.util.Scanner;
class RunningSum {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number of Elements:");
    int num=sc.nextInt();
        System.out.println("Enter the elements of array:");
    int[] arr=new int[num];
    for (int i = 0; i < num; i++) {
        arr[i]=sc.nextInt();  
    }
    int[] RunningSum=new int[arr.length];
    int sum=0;
    for(int i=0;i<arr.length;i++){
        sum+=arr[i];
        RunningSum[i]=sum;
    }
    System.out.println(Arrays.toString(RunningSum));
}  
}
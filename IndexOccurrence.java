// find the index of first occurrence
import java.util.Scanner;

class IndexOccurrence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int arrSize=sc.nextInt();
        System.out.println("Enter the Elements of Arrays: ");
        int[] arr=new int[arrSize];
        for(int i=0;i<arrSize;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the number You want to search: ");
        int num=sc.nextInt();
        int index=-1;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==num){
                index=i;
                break;
            }
        }
        System.out.println(index);
    }
}

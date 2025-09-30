import java.util.HashSet;
import java.util.Scanner;
class SubarrayZero2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array");
        int Sizearr = sc.nextInt();
        int arr[] = new int[Sizearr];
        System.out.println("Enter the elements of array");  
        for (int i = 0; i < Sizearr; i++) {
            arr[i] = sc.nextInt();
        }
        HashSet<Integer> set = new HashSet<>();
        int prefixsum = 0;
        boolean Found = false;
        for (int num : arr) {
            prefixsum += num;
            if (prefixsum == 0 || set.contains(prefixsum)) {
                Found = true;
                break;
            }
            set.add(prefixsum);
        }
        if (Found) {
            System.out.println("Subarray with zero sum exists.");
        } else {
            System.out.println("No subarray with zero sum found.");
        }
    }
}

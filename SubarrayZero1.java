import java.util.HashMap;

public class SubarrayZero1 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, -3, 4, -4 };
        int n = arr.length;
        int sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            sum += arr[i];
            if (sum == 0) {
                System.out.println("Subarray found from index 0 to " + i);
                return;
            }
            if (map.containsKey(sum)) {
                System.out.println("Subarray found from index " + (map.get(sum) + 1) + " to " + i);
                return;
            } else {
                map.put(sum, i);
            }
        }
        System.out.println("No subarray with sum 0 found");
    }
    
}

// check if an array contains duplicate
import java.util.HashSet;

class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        HashSet<Integer> set = new HashSet<>();
        boolean hasDuplicate=false;
        for(int num:arr){
            if (! set.add(num)) {
                hasDuplicate=true;
                break;
            }
        }
        System.out.println(hasDuplicate ?"yes":"'No");
    }
}

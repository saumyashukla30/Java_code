// it check if all elements in an array are distinct
import java.util.HashSet;

class DistinctElement {
    public static void main(String[] args) {
        int[] arr={21,12,33,54,12};
        HashSet<Integer> set=new HashSet<>();
        boolean distinct=true;
        for (int num:arr){
            if(!set.add(num)){
                distinct=false;
                break;
            }
        }
        System.out.println(distinct ? "yes":"No");
    }
}

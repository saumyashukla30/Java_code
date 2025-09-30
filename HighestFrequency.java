// Elements with Highest frequency
import java.util.*;
class HighestFrequency {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8};
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num, 0)+1);
        } 
        int maxFreq=0,element=-1;
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            if(entry.getValue()>maxFreq){
                maxFreq=entry.getValue();
                element=entry.getKey();
            }
        }
        System.out.println(element);
    }
}

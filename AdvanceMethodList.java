//Advance Method of List Interface
import java.util.*;
class AdvanceMethodList {
    public static void main(String[] args) {

        // List<String> LA = new ArrayList<>(List.of("A", "B", "C"));
        // ListIterator<String> itr = LA.listIterator(2);
        // while (itr.hasNext()) {
        //     System.out.println(itr.next() + " ");
        // }
        List<String>IL=new ArrayList<>(List.of("A","B","C","D"));
        List<String>sub=IL.subList(1,4);
        Iterator<String>itr=IL.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next()+" ");
        }
        }

    }


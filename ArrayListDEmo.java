import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

class ArrayListDEmo {

    // List<String> list = new ArrayList<>();
    // list.add("Apple");
    // list.add("Banana");
    // list.add("Apple");
    // System.out.println("ArrayList: " + list);
    // System.out.println("FirstElement:" + list.get(0));
    // list.add(1, "Orange");
    // System.out.println(list);
    // list.set(0, "Kiwi");
    // System.out.println(list);
    // list.remove(0);
    // System.out.println(list);
    // Advance method of ArrayList

    public static void main(String[] args) {
        // ArrayList<Integer,String> list = new ArrayList<>();
        // list.add(1,"A");
        // list.addAll(List.of(2,"B",3, "C"));
        // System.out.println(list);
        // not allowed
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple");
        System.out.println("ArrayList: " + list);
        ListIterator<String> il = list.listIterator();
        while (il.hasNext()) {
            System.out.println(il.next() + "");
        }
        list.subList(1, 2);
        System.out.println(list);
        list.replaceAll(str->str.toLowerCase());
        System.out.println(list);

        list.sort(Comparator.naturalOrder());
        System.out.println(list);

         

    }
}

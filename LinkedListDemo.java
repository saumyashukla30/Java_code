import java.util.LinkedList;
import java.util.List;

class LinkedListDemo {
public static void main(String[] args) {
    List<String> list=new LinkedList<>();
    list.add("Hello");
    list.add("my");
    list.add("name");
    list.add("is");
    list.add("Java");
    list.addLast("Really");
    list.addFirst("1");
    System.out.println(list);
    
    System.out.println(list.getFirst());
    System.out.println(list.getLast());
  
}    
}

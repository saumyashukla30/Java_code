import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHAshmapExample {
    public static void main(String[] args) {
        System.out.println("Example of LinkedHash Map");
        Map<Integer,String>map=new LinkedHashMap<>();
        map.put(1,"A");
        map.put(2,"B");
        map.put(3,"C");
        System.out.println(map);
        map.keySet().forEach(key->{
            System.out.println("Key is: "+key+" Value is: "+map.get(key));
        });
       for (Map.Entry<Integer,String> e:map.entrySet()){
        System.out.println("Key is: "+e.getKey()+" Value is: "+e.getValue());
       }
}
}

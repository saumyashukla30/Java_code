import java.util.HashMap;

public class ExampleHashmap {
    public static void main(String[] args) {
        System.out.println("Example HashMap");

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        System.out.println(map); // Prints whole map in {key=value} format
        
        System.out.println(map.get(1));
        if (map.containsKey(2)){
            System.out.println("Map contains the key you want");
        }
        else{
            System.out.println("Map does not contain the key you want");
        }
        System.out.println(map.size());
        if(map.size()==3){
            map.put(4,"Yes");
            System.out.println(map);
        }
        if (map.containsValue("A")) 
        {
            map.remove(1);
            map.put(5,"No");
            System.out.println(map);
        }
        map.clear();
        if (map.isEmpty()){
            System.out.println("All Entries are Deleted" );
        }
    }
}

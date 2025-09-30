import java.util.Enumeration;
import java.util.Vector;

class VectorDemo {
    public static void main(String[] args) {
        Vector<Integer> vector=new Vector<>();
        vector.addElement(1);
        vector.addElement(2);
        vector.addLast(0);
        System.out.println(vector);
        System.out.println("Element at index 1: "+vector.elementAt(0));
        System.out.println("First Element: "+vector.firstElement());
        System.out.println("Last: "+vector.lastElement());
        vector.insertElementAt(5, 3);
        // Enumeration
        Enumeration <Integer>e=vector.elements();
        while(e.hasMoreElements()){
            System.out.println("Enumeration value: "+e.nextElement());
        }
        System.out.println("Capacity: "+vector.capacity());
        }
        
        
    }


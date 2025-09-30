// Move Negative number to the begning
import java.util.Arrays;

class negativeNumberBeg {
    public static void main(String[] args) {
        int[] arr={1,-2,3,-4,5};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
// In Java, an array does NOT override the toString() method from the Object class.

// When you print an array directly, it prints:

// [ → means array

// I → type of array (I = int, D = double, etc.)

// @ followed by hash code → memory address-like value.

// This is not human-readable, just an internal representation.
// converts the array into human readable string.
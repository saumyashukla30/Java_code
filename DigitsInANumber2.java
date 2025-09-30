public class DigitsInANumber2 {
    // sum of the digits of a number
    static void PrintDigits(int n) {
        // if (n == 0) {
        // System.out.println("Number of digits: 1");
        // return;
        // }
        int sum = 0;
        while (n != 0) {

            int digit = n % 10; // Get the last
            sum = sum + digit;
            n = n / 10; // Remove the last digit

            System.out.print(sum); // Print the sum
        }
    }

    public static void main(String[] args) {
        int n = 3568;
        // PrintDigits(n);
      
        System.out.println((int) (Math.log10(n) + 1)); // Output: 5

    }

}

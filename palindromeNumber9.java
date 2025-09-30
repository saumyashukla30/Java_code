public class palindromeNumber9 {
    public static int Reverse(int n) {
        int revNum = 0;
        while (n != 0) {
            int digit = n % 10;
            if (revNum > Integer.MAX_VALUE / 10 || revNum < Integer.MIN_VALUE / 10) {
                return 0;
            }

            revNum = revNum * 10 + digit;// is step ke wajah se hamara no out of the range jasakta hai
            n = n / 10;

        }
        System.out.println(revNum);
        return revNum;
    }

    public static boolean isPalindrome(int n) {
        if (n < 0)
            return false;
        int revNum = Reverse(n);
        // return n == revNum;
        if(n==revNum){
            System.out.println("Palindrome");

        }
        else{
            System.out.println("Not palindrome");
        }
        return false;

    }

    public static void main(String[] args) {

        isPalindrome(3443);
    }

}

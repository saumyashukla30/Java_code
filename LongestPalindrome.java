import java.util.HashMap;

public class LongestPalindrome {
    public static int longestPalindrome(String s) {
        
        HashMap<Character, Integer> hm= new HashMap<>();
        //yea frequency map banayegi agar cha
        //character pehle se hai to uski frequency increase karegi
        //nahi hai to uski frequency 1 set karegi
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (hm.containsKey(c)) {
                hm.put(c, hm.get(c) + 1);
            } else {
                hm.put(c, 1);      
            }
           int ans=0;
           boolean isFirstOdd = false;
           for(Character key : hm.keySet()) {
                int count = hm.get(key);
                if (count % 2 == 0) {
                    ans += count; // Add even counts directly
                } else {
                   if(isFirstOdd== false) {
                       
                    
                    ans += count; // Add the largest even part of the odd count
                    isFirstOdd = true; // Mark that we have seen an odd count
                     } else {
                    ans += count - 1; // Add the largest even part of the odd count

                }
            }
            return ans;
        }
    }
        return 0;   
}


    public static void main(String[] args) {
        String s = "abccccdd";
        int result = longestPalindrome(s);
        System.out.println("Length of the longest palindrome: " + result);
    }
}

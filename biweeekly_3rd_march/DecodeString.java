public class DecodeString {
    public static void main(String[] args) {
        // Inputs
        String s = "123";

        // Answer
        int result = numDecodings(s);
        System.out.println(result);

    }


    public static int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') return 0;
        
        int prev1 = 1;  
        int prev2 = 1;  
        
        for (int i = 2; i <= s.length(); i++) {
            int current = 0;
            
            if (s.charAt(i - 1) != '0') {
                current += prev1;
            }
            
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                current += prev2;
            }
            
            prev2 = prev1;
            prev1 = current;
        }
        
        return prev1;
    }
}

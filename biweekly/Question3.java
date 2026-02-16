class Question3 {
    public static void main(String[] args) {
        String s = "abacd";
        if (s == null || s.length() <= 1) {
            System.out.println("");
            return ;
        }

        String rev = new StringBuilder(s).reverse().toString();
        String temp = s + "#" + rev;

        int[] string = new int[temp.length()];
        helper(temp, string);

        int longestPalPrefix = string[temp.length() - 1];

        String suffix = s.substring(longestPalPrefix);
        StringBuilder result = new StringBuilder(suffix).reverse();

        System.out.println(result.toString() + s); 
    }

    private static void helper(String str, int[] string) {
        int len = 0;
        int i = 1;

        while (i < str.length()) {
            if (str.charAt(i) == str.charAt(len)) {
                len++;
                string[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = string[len - 1];
                } else {
                    string[i] = 0;
                    i++;
                }
            }
        }
    }
}




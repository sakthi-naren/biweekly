class Question2 {
    public static void main(String[] args) {
        String croakOfFrogs = "crocakroak";
        int[] count = new int[5]; 
        int activeFrogs = 0;
        int maxFrogs = 0;

        for (char ch : croakOfFrogs.toCharArray()) {
            int index = "croak".indexOf(ch);

            if (index == 0) { 
                
                count[0]++;
                activeFrogs++;
                maxFrogs = Math.max(maxFrogs, activeFrogs);
            } else {
                
                if (count[index - 1] == 0) {
                    System.out.println(-1);
                    return;
                }

                count[index - 1]--;
                count[index]++;
                
                if (index == 4) {
                    
                    count[4]--;
                    activeFrogs--;
                }
            }
        }

        if (activeFrogs != 0) {
            System.out.println(-1);
            return;
        }

        System.out.println(maxFrogs);
    }
}

public class MaximumProfit {
    public static void main(String[] args) {

        // Inputs
        int[] prices = {7,1,2,3,4,6,2};

        //Answer
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        
        for (int n : prices) {
            if (n < minPrice) {
                minPrice = n;
            } else {
                int profit = n - minPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        
        System.out.println(maxProfit); 

    }
}

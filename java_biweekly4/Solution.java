import java.util.*;

class Solution{
    public static void main(String[] args) {
        System.out.println(MaximumProductOfWordLengths(new ArrayList<>(Arrays.asList("abcw", "baz", "foo", "bar", "xtfn", "abcdef"))));
        System.out.println(findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    public static int MaximumProductOfWordLengths(ArrayList<String> words) {
        int n = words.size();
        int[] totalBits = new int[n];
        int[] lengths = new int[n];

        for(int i = 0; i < n; i++) {
            String word = words.get(i);
            int currentBit = 0;

            for(char c : word.toCharArray()) {
                currentBit |= 1 << (c - 'a');
            }

            totalBits[i] = currentBit;
            lengths[i] = word.length();
        }

        int maxProduct = 0;

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if((totalBits[i] & totalBits[j]) == 0) {
                    maxProduct = Math.max(maxProduct, lengths[i] * lengths[j]);
                }
            }
        }

        return maxProduct;
    }

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();

        for(int num : nums){
            queue.add(num);
            if(queue.size() > k){
                queue.poll();
            }
        }

        return queue.peek();
    }

}






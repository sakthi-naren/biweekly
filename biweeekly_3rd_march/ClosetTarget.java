public class ClosetTarget {
    public static void main(String[] args) {
        // Inputs
        int[] nums = {0,0,0};
        int target = 1;

        //Answer
        int closestTarget = Integer.MIN_VALUE;

        for(int i = 0 ; i < nums.length ; i++) {
            int currentSum = 0;
            for(int j = i ; j < nums.length ; j++) {
                currentSum += nums[j];
                if(Math.abs(target - currentSum) < Math.abs(target - closestTarget)) {
                    closestTarget = currentSum;
                }
            }
        }

        System.out.println(closestTarget);




    }
}

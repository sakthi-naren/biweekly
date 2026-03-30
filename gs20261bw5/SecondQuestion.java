import java.util.ArrayList;

public class SecondQuestion {
    // second question
    int solve(ArrayList<Integer> nums) {
        int k = 0;

        for (int i = 0; i < nums.size(); i++) {
            int current = nums.get(i);

            if (k < 2 || current != nums.get(k - 2)) {
                nums.set(k, current);
                k++;
            }
        }

        return k;
    }
}

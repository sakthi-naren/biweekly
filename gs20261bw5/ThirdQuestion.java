import java.util.ArrayList;

public class ThirdQuestion {
    // third question
    public int solve(ArrayList<ArrayList<Integer>> arr) {
        int primary = 0;
        int secondary = 0;

        int row = 0;
        int column1 = 0;
        int column2 = arr.size() - 1;

        for (int i = 0; i < arr.size(); i++) {
            primary += arr.get(row).get(column1);
            secondary += arr.get(row).get(column2);
            column1++;
            column2--;
            row++;
        }

        return Math.abs(primary - secondary);
    }
}

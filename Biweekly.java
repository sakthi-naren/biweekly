import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Biweekly {
    public static int sherlockAndAnagrams(String s) {
        Map<String, Integer> map = new HashMap<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String sub = s.substring(i, j);

                char[] chars = sub.toCharArray();
                Arrays.sort(chars);
                String sortedSub = new String(chars);

                map.put(sortedSub, map.getOrDefault(sortedSub, 0) + 1);
            }
        }

        int totalPairs = 0;

        for (int count : map.values()) {
            totalPairs += (count * (count - 1)) / 2;
        }

        return totalPairs;

    }

    public static String larrysArray(List<Integer> arr) {
        int count = 0;
        int n = arr.size();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr.get(i) > arr.get(j)) {
                    count++;
                }
            }
        }

        return (count % 2 == 0) ? "YES" : "NO";

    }

    public static int countingValleys(int steps, String path) {
        int level = 0;
        int valleysCount = 0;

        for (int i = 0; i < steps; i++) {
            if (path.charAt(i) == 'U') {
                level++;
                if (level == 0)
                    valleysCount++;
            } else
                level--;
        }
        return valleysCount;
    }

}
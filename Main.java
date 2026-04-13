class Main {
    public static String dayOfProgrammer(int year) {
        boolean isLeapYear = year > 1918 && ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) ? true : false;
        boolean julianLeapYear = year < 1918 && year % 4 == 0;
        System.out.println(isLeapYear);
        if (year == 1918) {
            return "26.09.1918";
        } else if (isLeapYear || julianLeapYear) {
            return "12.09." + year;
        }
        return "13.09." + year;

    }

    public static List<Integer> serviceLane(int n, List<List<Integer>> cases, List<Integer> width) {
        List<Integer> result = new ArrayList<>();
        for (List<Integer> arr : cases) {
            int capacity = Integer.MAX_VALUE;
            for (int i = arr.get(0); i <= arr.get(1); i++) {
                capacity = Math.min(width.get(i), capacity);
            }
            result.add(capacity);
        }
        return result;

    }

    public static void countApplesAndOranges(int s, int t, int a, int b, List<Integer> apples, List<Integer> oranges) {
        int appleCount = 0;
        for (Integer apple : apples) {
            int d = 0;
            if (apple >= 0)
                d = a + apple;
            else
                d = a - (-apple);
            if (d >= s && d <= t) {
                appleCount++;
            }
        }
        System.out.println(appleCount);

        int orangeCount = 0;
        for (Integer orange : oranges) {
            int d = 0;
            if (orange >= 0)
                d = b + orange;
            else
                d = b - (-orange);
            if (d >= s && d <= t)
                orangeCount++;
        }
        System.out.println(orangeCount);
    }
}
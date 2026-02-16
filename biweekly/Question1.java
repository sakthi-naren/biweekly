import java.util.Arrays;
import java.util.Comparator;

class Question1 {
    public static void main(String[] args) {
        String sentence = "Leetcode makes me happy";
        String[] strings = sentence.split(" ");

        Arrays.sort(strings, Comparator.comparingInt(String::length));

        String result = String.join(" ", strings);
        System.out.println(result);
    }
}

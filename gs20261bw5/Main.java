
class Main {

    // first Question
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length())
            return false;
        return isValidInterleave(s1, s2, s3);

    }

    private boolean isValidInterleave(String s1, String s2, String s3) {
        if (s3.length() == 0)
            return true;

        boolean takeS1 = false;
        boolean takeS2 = false;

        if (s1.length() > 0 && s3.charAt(0) == s1.charAt(0)) {
            takeS1 = isValidInterleave(s1.substring(1), s2, s3.substring(1));
        }

        if (s2.length() > 0 && s3.charAt(0) == s2.charAt(0)) {
            takeS2 = isValidInterleave(s1, s2.substring(1), s3.substring(1));
        }

        return takeS1 || takeS2;
    }

}

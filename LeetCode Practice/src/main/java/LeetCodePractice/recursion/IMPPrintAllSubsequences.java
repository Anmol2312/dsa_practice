package LeetCodePractice.recursion;

// https://www.youtube.com/watch?v=u-HgzgYe8KA
public class IMPPrintAllSubsequences {
    public static StringBuilder s = new StringBuilder();
    public static void allSubsequences(String input, int idx, String subSequence) {

        if(idx == input.length()) {
            System.out.println(subSequence);
            return;
        }

        char c = input.charAt(idx);
        // get added to subseq
        allSubsequences(input, idx+1, subSequence+c);
        // don't add to subsequence
        allSubsequences(input, idx+1, subSequence);
    }
    public static void main(String[] args) {
        String input = "abc";
        allSubsequences(input, 0, "");
    }
}
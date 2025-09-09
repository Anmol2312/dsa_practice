package LeetCodePractice.recursion;

import java.util.HashSet;

// https://www.youtube.com/watch?v=u-HgzgYe8KA
public class IMPPrintAllUniqueSubsequences {
    public static StringBuilder s = new StringBuilder();
    public static void allSubsequences(String input, int idx, String subSequence, HashSet<String> hs) {

        if(idx == input.length()) {
            if(!hs.contains(subSequence)) {
                System.out.println(subSequence);
                hs.add(subSequence);
            }
            return;
        }

        char c = input.charAt(idx);
        // get added to subseq
        allSubsequences(input, idx+1, subSequence+c, hs);
        // don't add to subsequence
        allSubsequences(input, idx+1, subSequence, hs);
    }
    public static void main(String[] args) {
        String input = "aaa";
        HashSet<String> hs = new HashSet<>();
        allSubsequences(input, 0, "", hs);
    }
}
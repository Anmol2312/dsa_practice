package LeetCodePractice.recursion;

import java.util.HashMap;
import java.util.HashSet;

// https://www.youtube.com/watch?v=u-HgzgYe8KA
public class IMPPrintOldPhoneKeypadCombinations {

    public static void printKeypadCombinations(String inputNumbers, int idx, String combination, HashMap<String,String> hm) {

        

    }
    public static void main(String[] args) {
        String input = "23";
        HashMap<String,String> hm = new HashMap<>();
        hm.put("0", ".");
        hm.put("1", "abc");
        hm.put("2", "def");
        hm.put("3", "ghi");
        hm.put("4", "jkl");
        hm.put("5", "mno");
        hm.put("6", "pqrs");
        hm.put("7", "tu");
        hm.put("8", "vwx");
        hm.put("9", "yz");

        printKeypadCombinations(input, 0, "", hm);
    }
}
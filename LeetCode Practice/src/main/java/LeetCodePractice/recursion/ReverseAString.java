package LeetCodePractice.recursion;

public class ReverseAString {
    public static void reverseAString(String s, int len) {
        // if pointer reaches the end - return
        if(len == 0) {
            System.out.print(s.charAt(len));
            return;
        }
        System.out.print(s.charAt(len));
        reverseAString(s, len-1);
    }

    public static void main(String[] args) {
        String s = "abcdefghi";
        int len = s.length()-1;
        reverseAString(s, len);
    }
}

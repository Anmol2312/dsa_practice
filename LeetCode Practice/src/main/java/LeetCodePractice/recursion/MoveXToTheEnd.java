package LeetCodePractice.recursion;

public class MoveXToTheEnd {
    public static StringBuilder s = new StringBuilder();
    public static void moveXToEnd(String input, int count, int idx) {
        if(idx == input.length()) {
            while (count>0) {
                s.append('x');
                count--;
            }
            System.out.println(s);
            return;
        }

        if(input.charAt(idx) == 'x') {
            moveXToEnd(input, count+1, idx+1);
        } else {
            s.append(input.charAt(idx));
            moveXToEnd(input, count, idx+1);
        }
    }
    public static void main(String[] args) {
        String input = "axbcxxd";
        moveXToEnd(input, 0, 0);
    }
}
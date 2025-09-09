package LeetCodePractice.recursion;

public class SumOfNaturalNum {
    public static void sumNum(int n, int sum, int m) {
        if(n>m) {
            System.out.println(sum);
            return;
        }
        sum = sum + n;
        sumNum(n+1, sum, m);
    }

    public static void main(String[] args) {
        int n = 1;
        int sum = 0;
        int m = 5;
        sumNum(n, sum, m);
    }
}

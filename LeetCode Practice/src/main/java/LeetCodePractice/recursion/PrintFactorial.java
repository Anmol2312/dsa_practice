package LeetCodePractice.recursion;

public class PrintFactorial {
    public static int calcFactorial(int n) {
        if(n ==1 || n == 0) {
            return 1;
        }
        int factNMinusOne = calcFactorial(n-1);
        int factorial = n*factNMinusOne;
        return factorial;
    }

    public static void main(String[] args) {
        int n = 5;
        int fact = calcFactorial(n);
        System.out.println(fact);
    }
}

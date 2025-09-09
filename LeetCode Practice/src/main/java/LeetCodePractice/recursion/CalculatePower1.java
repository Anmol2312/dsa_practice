package LeetCodePractice.recursion;

//With stack height ~ n
public class CalculatePower1 {
    public static int calcPower(int x, int n, int stackHeight) {
        if(n == 0) {
            // print stackHeight here agar 1 baar print karvana hai before returning
            System.out.println(stackHeight);
            return 1;
        }
        if(x == 0) {
            return 0;
        }
        int powNm1 = calcPower(x, n-1, stackHeight+1 );
        int powN = powNm1 * x;
        // No need to print stackHeight here because it would print for each recursion
        return powN;
    }

    public static void main(String[] args) {
        int n = 5;
        int x = 2;
        int stackHeight = 1;
        int ans = calcPower(x, n, stackHeight);
        System.out.println(ans);
    }
}

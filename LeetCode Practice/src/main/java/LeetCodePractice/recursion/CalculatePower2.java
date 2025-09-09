package LeetCodePractice.recursion;

//With stack height is logn since we made a binary tree of powers Ref: https://www.youtube.com/watch?v=5Boqfjissv0
public class CalculatePower2 {
    public static int calcPower(int x, int n, int stackHeight) {
        if(n == 0) {
            // by printing stackHeight here, I'm getting multiple outputs
            // since it traversed the base case multiple times at each leaf
            System.out.println(stackHeight);
            return 1;
        }
        if(x == 0) {
            return 0;
        }
        // if n is even
        if(n%2 == 0)
            return calcPower(x,n/2, stackHeight+1)*calcPower(x,n/2, stackHeight+1);
        else
            return calcPower(x,n/2, stackHeight+1)*calcPower(x,n/2, stackHeight+1)*x;
    }

    public static void main(String[] args) {
        int n = 5;
        int x = 2;
        int stackHeight = 1;
        int ans = calcPower(x, n, stackHeight);
        System.out.println(ans);
    }
}

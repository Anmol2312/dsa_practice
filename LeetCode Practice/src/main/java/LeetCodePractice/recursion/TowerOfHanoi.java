package LeetCodePractice.recursion;

// Very good explanation using Euler's diagram : https://www.youtube.com/watch?v=QDBrZFROuA0&list=PL-Jc9J83PIiFxaBahjslhBD1LiJAV7nKs&index=12
public class TowerOfHanoi {
    public static void towerOfHanoi(int n, String source, String helper, String destintion) {
        if(n == 1) {
            System.out.println("Transfer disk from "+ source+ " to "+ destintion);
            return;
        }
        towerOfHanoi(n-1, source, destintion ,helper);
        System.out.println("Transfer disk from "+ source+ " to "+ destintion);
        towerOfHanoi(n-1, helper, source, destintion);
    }

    public static void main(String[] args) {
        int n = 3;
        towerOfHanoi(n, "S", "H", "D");
    }
}

package LeetCodePractice.recursion;

// Understanding recursion traversal : https://www.youtube.com/watch?v=R7qja_gZrvI&list=PL-Jc9J83PIiFxaBahjslhBD1LiJAV7nKs&index=10
public class IMPPrintZigZag {
    public static void printZigZag(int n) {
        if(n == 0) {
            return;
        }
        System.out.println("Pre "+ n); // This is called preZone OR left traversal of tree
        printZigZag(n-1);
        System.out.println("In "+ n); // This is called inZone
        printZigZag(n-1);
        System.out.println("Post "+ n); // // This is called postZone OR right traversal of tree
    }

    public static void main(String[] args) {
        int n = 2;
        printZigZag(n);
    }
}

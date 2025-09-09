package LeetCodePractice.recursion;

public class DisplayArrUsingRecursion {
    public static void printArrUsingRecursion(int[] arr, int idx) {
        if(idx == 0) {
            System.out.println(arr[idx]);
            return;
        }
        printArrUsingRecursion(arr, idx-1);
        System.out.println(arr[idx]);
    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int idx = 4;
        printArrUsingRecursion(arr, idx);
    }
}

package LeetCodePractice.recursion;

public class DisplayReverseArrUsingRecursion {
    public static void printArrUsingRecursion(int[] arr, int idx) {
        if(idx == 0) {
            System.out.println(arr[idx]);
            return;
        }
        System.out.println(arr[idx]);
        printArrUsingRecursion(arr, idx-1);
    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int idx = 4;
        printArrUsingRecursion(arr, idx);
    }
}

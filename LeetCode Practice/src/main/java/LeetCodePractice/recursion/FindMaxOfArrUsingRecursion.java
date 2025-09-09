package LeetCodePractice.recursion;

public class FindMaxOfArrUsingRecursion {
    public static int findMaxOfArrUsingRecursion(int[] arr, int idx) {
        if(idx == arr.length) {
            return -1; // return lowest int instead
        }
        int max = findMaxOfArrUsingRecursion(arr, idx+1);
        return Math.max(max,(arr[idx]));
    }

    public static void main(String[] args) {
        int arr[] = {60,10, 20, 80, 30, 40, 50};
        // ques condition: index 0 would be passed initially
        int idx = 0;
        int max = findMaxOfArrUsingRecursion(arr, idx);
        System.out.println(max);
    }
}

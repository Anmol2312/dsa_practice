package LeetCodePractice.recursion;

public class FindFirstOccurrenceUsingRecursion {
    public static int findFirstOccurrenceUsingRecursion(int[] arr, int idx, int x) {
        if(idx == arr.length) {
            return -1;
        }
        // this could be optimized
//        int i = findLastOccurrenceUsingRecursion(arr, idx+1, x);
//        if(arr[idx] == x) {
//            return idx;
//        } else {
//            return i;
//        }

        // optimized: call recursion only when it is not found, else return from there
        if(arr[idx] == x) {
            return idx;
        } else {
            int i = findFirstOccurrenceUsingRecursion(arr, idx+1, x);
            return i;
        }

    }

    public static void main(String[] args) {
        int arr[] = {180, 60, 10, 20, 80, 30, 40, 50, 80};
        int idx = 0;
        int x = 80;
        int max = findFirstOccurrenceUsingRecursion(arr, idx, x);
        System.out.println(max);
    }
}

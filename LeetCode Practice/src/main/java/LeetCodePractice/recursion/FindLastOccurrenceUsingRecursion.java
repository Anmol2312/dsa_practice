package LeetCodePractice.recursion;

public class FindLastOccurrenceUsingRecursion {
    public static int findLastOccurrenceUsingRecursion(int[] arr, int idx, int x) {
        if(idx == arr.length) {
            return -1;
        }
        int i = findLastOccurrenceUsingRecursion(arr, idx+1, x);
        if(i == -1) {
            if (arr[idx] == x) {
                return idx;
            } else {
                return -1;
            }
        } else {
            return i;
        }
    }

    public static void main(String[] args) {
        int arr[] = {180, 60, 10, 20, 80, 30, 40, 50, 80};
        int idx = 0;
        int x = 80;
        int max = findLastOccurrenceUsingRecursion(arr, idx, x);
        System.out.println(max);
    }
}

package LeetCodePractice.recursion;

public class CheckSortedArray {

    public static void checkSortedArr(int[] arr, int idx, int curr) {
        if(idx == arr.length) {
            System.out.println("Sorted");
            return;
        }

        if(arr[idx] > curr) {
            checkSortedArr(arr, idx+1, arr[idx]);
        } else {
            System.out.println("NOT Sorted");
        }
    }
    public static void main(String[] args) {
//        int[] arr = {1,3,5,8,10,100};
//        int[] arr = {1,3};
        int[] arr = {1,3,0};
        checkSortedArr(arr, 1, 1);
    }
}
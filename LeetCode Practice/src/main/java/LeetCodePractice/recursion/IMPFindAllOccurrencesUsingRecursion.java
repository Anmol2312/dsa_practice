package LeetCodePractice.recursion;

// The most interesting part of this prob is to decide what size of array should be initialised
// and how do we create it
// https://www.youtube.com/watch?v=bQkwHBaNioE&list=PL-Jc9J83PIiFxaBahjslhBD1LiJAV7nKs&index=24
public class IMPFindAllOccurrencesUsingRecursion {
    public static int[] findAllOccurrencesUsingRecursion(int[] arr, int idx, int x, int fsf) {
        if(idx == arr.length) {
            return new int[fsf];
        }
        if(arr[idx] == x) {
            int[] res = findAllOccurrencesUsingRecursion(arr, idx + 1, x, fsf + 1);
            res[fsf] = idx;
            return res;
        } else {
            int[] res = findAllOccurrencesUsingRecursion(arr, idx + 1, x, fsf);
            return res;
        }
    }

    public static void main(String[] args) {
        int arr[] = {80, 60, 10, 20, 80, 30, 40, 50, 80};
        int idx = 0;
        int x = 80;
        int fsf = 0; // number of times found so far
        int[] res = findAllOccurrencesUsingRecursion(arr, idx, x, fsf);
        for (int re : res) {
            System.out.print(re + " ");
        }
    }
}

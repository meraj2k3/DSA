import java.util.*;

public class Main5 {

    static long maxSumK(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            return -1;
        }   
        long sum=0;
        for(int i=0; i<k; i++) {
            sum += arr[i];
        }
        long maxSum=sum;
        for(int i=1; i<=arr.length-k; i++) {
            sum += arr[i+k-1] - arr[i-1];
            if(sum>maxSum) {
                maxSum=sum;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] a = {4};
        System.out.println(maxSumK(a, 1));
    }
}
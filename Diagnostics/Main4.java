import java.util.*;

public class Main4 {

    static boolean hasPairWithSum(int[] arr, int target) {
        if(arr == null || arr.length <= 1) return false;
        long sum=0;
        int left=0, right=arr.length-1;
        while( left < right) {
            sum = (long) arr[left]+arr[right];
            if(sum==target) {
                return true;
            }
            else if(sum<target) {
                left++;
            }
            else right--;
        }
        return false;
    }
    static boolean hasPairWithSum(int[] arr, int target) {
        if(arr == null || arr.length <= 1) return false;
        Set<Long> st = new HashSet<>();
        for(int num: arr) {
            long complement = (long)target-num;
            if(st.contains(complement)) {
                return true;
            }
            st.add((long)num);  
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {1,3,4,6,9};
        System.out.println(hasPairWithSum(a, 2));
    }
}
import java.util.*;

public class Main3 {

    static int binarySearch(int[] arr, int target) {
        int low=0, high=arr.length-1;
        while(low<=high) {
            int mid=low+(high-low)/2;
            if(arr[mid]==target) {
                return mid;
            }
            else if(arr[mid]>target) {
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        return -1;
    }
    static int firstOccurence1(int[] arr, int target) {
        if(arr.length==0) return -1;
        int mid=-1;
        int low=0, high=arr.length-1;
        while(low<=high) {
            mid=low+(high-low)/2;
            if(arr[mid]==target) {
                high=mid-1;
            }
            else if(arr[mid]>target) {
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        if(low==arr.length || arr[low]!=target){
            return -1;
        }
        return low;
    }

    //Optimal solution for first occurence of duplicate element in a sorted array
    static int firstOccurence2(int[] arr, int target) {
        int ans=-1;
        int low=0, high=arr.length-1;
        while(low<=high) {
            int mid=low+(high-low)/2;
            if(arr[mid]==target) {
                ans=mid;
                high=mid-1;
            }
            else if(arr[mid]>target) {
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {2,2,2};
        System.out.println(firstOccurence2(a,2));
    }
}
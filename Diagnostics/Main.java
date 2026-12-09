package Diagnostics;
import java.util.*;

public class Main {

    static void reverse(int[] arr) {
        if(arr.length == 0) return;
        int low=0, high=arr.length - 1;
        while(low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++; high--;
        }
    }

    static boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] hasharr = new int[26];
        for(int i=0; i<s.length(); i++) {
            hasharr[s.charAt(i) - 'a']++;
            hasharr[t.charAt(i) - 'a']--;
        }
        for(int i=0; i<26; i++) {
            if(hasharr[i] != 0) return false;
        }
        return true;
    }

    static int secondLargest(int[] arr) {
        int n = arr.length;
        if(n <= 1) return -1;
        long max = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        for(int i=0; i<n; i++) {
            if(arr[i]>max) {
                second = max;
                max = arr[i];
            }
            else if(arr[i]>second && arr[i]<max) {
                second = arr[i];
            }
        }
        // for(int i=0; i<n; i++) {
        //     if(arr[i]>max) {
        //         max=arr[i];
        //     }
        // }
        // for(int i=0; i<n; i++) {
        //     if((arr[i]>second) && (arr[i]!=max)) {
        //         second = arr[i];
        //         flag=1;
        //     }
        // }
        if(second == Long.MIN_VALUE) return -1;
        return (int)second;
    }

    static void moveZeroesToEnd(int[] arr) {
        int n = arr.length;
        int left=0, right;
        for(right=0; right<n; right++) {
            if(arr[right] == 0) {
                int temp = arr[right];
                arr[right]=arr[left];
                arr[left]=temp;
                left++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0; i<n; i++) {
            a[i] = sc.nextInt();
        }
        moveZeroesToEnd(a);
        for(int x: a) {
            System.out.print(x+" ");
        }
    }
}

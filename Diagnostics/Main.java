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

    static void reverseRange(int[] arr, int i, int j) {
        if(arr.length == 0) return;
        int low=0, high=arr.length - 1;
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; j--;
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
            if(arr[right] != 0) {
                int temp = arr[right];
                arr[right]=arr[left];
                arr[left]=temp;
                left++;
            }
        }
    }

    static boolean isPalindrome(String s) {
        int low=0, high=s.length()-1;
        while(low < high) {
            while (low < high && !Character.isLetterOrDigit(s.charAt(low)))  low++;
            while (low < high && !Character.isLetterOrDigit(s.charAt(high))) high--;
            if(Character.isLetterOrDigit(s.charAt(low)) && Character.isLetterOrDigit(s.charAt(high))) {
                if(Character.toLowerCase(s.charAt(low)) != Character.toLowerCase(s.charAt(high))) {
                    return false;
                }
                else {
                    low++; high--;
                }  
            }
        }
        return true;
    }

    static void simpleRotateRightByK(int[] arr, int k) {
        int n=arr.length;
        if(n==0) return;
        k = k%n;
        if(k==0) return;
        int[] a = new int[n];
        for(int i=0; i<k; i++) {
            a[i]=arr[n-k+i];
        }
        for(int i=k; i<n; i++) {
            a[i] = arr[i-k];
        }
        for(int i=0; i<n; i++) {
            arr[i]=a[i];
        }
    }

    static void rotateRightByK(int[] arr, int k) {
        int n=arr.length;
        if(n==0) return;
        k = k%n;
        if(k==0) return;
        reverseRange(arr, 0, n-k-1);
        reverseRange(arr, n-k, n-1);
        reverseRange(arr, 0, n-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter k: ");
        int k=sc.nextInt();
        System.out.println("Enter size of array: ");
        int n=sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter array elements: ");
        for(int i=0; i<n; i++) {
            a[i]=sc.nextInt();
        }
        rotateRightByK(a,k);
        for(int i=0; i<n; i++) {
            System.out.print(a[i]+" ");
        }
    }
}

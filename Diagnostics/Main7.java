import java.util.*;

public class Main7 {

    static int missingNumber(int[] arr) {
        int n = arr.length;
        if(n==1 && arr[0]==0) return 1;
        else if(n==1 && arr[0]==1) return 0;
        int[] newArr = new int[n+1];
        Arrays.fill(newArr, -1);
        for(int i=0; i<n; i++) {
            newArr[arr[i]] = arr[i];
        }
        if(newArr[0] != 0) return 0;
        int i;
        for(i=0; i<=n; i++) {
            if(newArr[i]==-1) {
                return newArr[i-1]+1;
            }
        }
        
        if(i==(n+1)) return newArr[n-1]+1;
        return -1;
    }

    static long missingNumberOptimal(int[] arr) {
        int n = arr.length;
        long sum = (long)n*(n+1)/2;
        long actualSum = 0;
        for(int i=0; i<n; i++) {
            actualSum = actualSum + arr[i];
        }
        return (sum - actualSum);
    }

    public static void main(String[] args) {
        int[] arr={1,0,3};
        System.out.println(missingNumberOptimal(arr));
    }
}
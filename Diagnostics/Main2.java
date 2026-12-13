import java.util.*;

public class Main2 {

    static boolean hasDuplicate(int[] arr) {
        if(arr.length<=1) return false;
        HashSet<Integer> st = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
            if(st.contains(arr[i])) {
                return true;
            }
            else {
                st.add(arr[i]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr = {2,1,3,2};
        boolean res = hasDuplicate(arr);
        if(res) System.out.println(res);
        else System.out.println(res);
    }
}
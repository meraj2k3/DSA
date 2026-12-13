import java.util.*;

public class Main {

    static int trailingZeroes(int n){
        int count = 0;
        //A solution that works for small numbers but does not work for big numbers near Integer.MAX_VALUE
        // for(int i=5; i<n; i*=5) {
        //     count += n/i;
        // }

        //Optimal solution:
        while(n>=5) {
            n /= 5;
            count += n;
        }
        return count;
    }

    static int gcd(int a, int b) {
        int remainder;
        while(b != 0) {
            remainder = a%b;
            a = b;
            b = remainder;
        }
        return a;
    }

    static long lcm(int a, int b){
        long lcm = (long)(a/gcd(a,b)) * b;
        return lcm;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        System.out.println(gcd(num1,num2));
    }
}
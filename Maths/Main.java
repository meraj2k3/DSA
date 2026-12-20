import java.io.*;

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

    static long reverse(int n) {
        long copy = Math.abs((long)n);
        long rev=0;
        // int copy = n;
        while(copy != 0) {
            int digit = (int)(copy%10);
            rev = 10*rev + digit;
            copy = copy/10;
        }
        if(n<0) {
            rev = (-rev);
        }
        return rev;
    }

    static boolean isPalindrome(int n) {
        if(n<0 || ((n!=0) && (n%10)==0)) return false;
        long rev=0;
        int copy = n;
        while(copy != 0) {
            int digit = copy%10;
            rev = 10*rev + digit;
            copy /= 10;
        }
        return (rev == n);
    }

    static boolean isArmstrong(int n) {
        if(n<0) return false;
        if(n == 0) return true;
        int count=0;
        int copy = n;
        while(copy != 0) {
            count++;
            copy/=10;
        }
        long sum = 0;
        copy = n;
        while(copy != 0) {
            int digit = copy%10;
            long power = 1;
            for (int i = 0; i < count; i++) {
                power *= digit;
            }
            sum = sum + power;
            copy /= 10;
        }
        return sum == n;
    }

    static boolean isPrime(int n) {
        for(int i=2; i<=n/i; i++) {
            if(n%i == 0) return false;
        }
        return true;
    }

    static void countPrimes(int n) {
        if(n<=1) {
            System.out.println(0);
            return;
        }
        int count = 0;
        boolean[] isComposite = new boolean[n+1];
        StringBuilder sb = new StringBuilder();
        for(int i=2; i<=n; i++) {
            if(!isComposite[i]) {
                count++;
                sb.append(i).append(" ");

                //Option 1 for ensuring i*i overflow safety:
                //using an if condition guard for inner loop
                // if(i <= n/i) {
                //     for(int j=i*i; j<=n; j++) {
                //         isComposite[j] = true;
                //     }
                // }

                //Option 2 for i*i overflow safety:
                //casting i*i before calculating the square and storing it in long j
                //and then casting j to int in the index.
                for(long j=(long)i*i; j<=n; j+=i) {
                    isComposite[(int)j] = true;
                }
            }
        }
        if(sb.length()!=0) {
            sb.setLength(sb.length() - 1);
        }
        System.out.println(count);
        System.out.println(sb);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int num=Integer.parseInt(br.readLine().trim());
        countPrimes(num);
    }
}

public class Solution {
    public static long fibonacci(long n) {
        if (n < 0) {
            return -1;
        }
        if (n==0) return 0;
        if (n == 1) return 1;
        if (n>93) {
            return Long.MAX_VALUE;
        }
        long f0 = 0;
        long f1 = 1;
        long fn = 0;

        for (int i = 2; i <= n; i++ ) {
            fn = f0 + f1;
            f0 = f1;
            f1 = fn;
        }
        return fn;
    }
    public static void main(String[] args) {
        System.out.println("ham fibonnaci toi 5 la " + Solution.fibonacci(5));
        System.out.println("ham fibonnaci toi 10 la " + Solution.fibonacci(10));
    }
}

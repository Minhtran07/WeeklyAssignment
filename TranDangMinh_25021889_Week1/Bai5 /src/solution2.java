public class solution2 {
    public long reverse(long n) {
        long reversed = 0;
        while (n!=0) {
            reversed = reversed * 10 + (n%10);
            n /= 10;
        }
        if (reversed > Integer.MAX_VALUE) return 0;

        return reversed;
    }
    public static void main(String[] args) {
        solution2 solution = new solution2();
        long[] testcases = {-123,43,1234, 0, 1232132841982389L};
        for (long x : testcases){
            long res = solution.reverse(x);
            System.out.println("dao nguoc cua so " + x + " la " + res);
        }
        System.out.println((-5%10));
    }
}
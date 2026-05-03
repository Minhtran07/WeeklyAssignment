
public class Solution{
    public boolean isPrime(int n) {
        if (n<= 1) return false;
        for (int i =2; i*i <= n; i ++) {
            if (n%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println("so 2 la so nguyen to :" + solution.isPrime(2));
        System.out.println("so 12 la so nguyen to :" + solution.isPrime(12));
        System.out.println("so 17 la so nguyen to :" + solution.isPrime(17));
    }
}
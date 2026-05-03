public class Solution1 {
    public int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b!=0) {
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println("gcd(10,5):" + solution.gcd(10, 5));
        System.out.println("gcd(10,5):" + solution.gcd(0, 5));
        System.out.println("gcd(10,5):" + solution.gcd(10, 0));
        System.out.println("gcd(10,5):" + solution.gcd(0, 0));
    }
}

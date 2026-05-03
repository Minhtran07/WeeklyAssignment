public class Solution {
    public boolean isPalindrome(int n) {
        if (n<0) return false;
        if (n%10==0 && n !=0) return false;
        int original = n;
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        return original == reversed;
    }
    public static void main(String[] args){
        Solution solution = new Solution();
        System.out.println("so 121 la so palindrome:" + solution.isPalindrome(121));
        System.out.println("so 123 la so palindrome:" + solution.isPalindrome(123));
    }   
}

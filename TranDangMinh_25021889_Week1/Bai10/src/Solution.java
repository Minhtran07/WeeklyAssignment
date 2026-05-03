public class Solution {
    public static int secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int largest = Integer.MIN_VALUE;
        int sndlargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                sndlargest = largest;
                largest = arr[i];
            } else if (arr[i] > sndlargest && arr[i] < largest) {
                sndlargest = arr[i];
            }
        }
        return (sndlargest == Integer.MIN_VALUE) ? -1 : sndlargest;
    }
        public static void main(String[] args) {
        Solution sol = new Solution();

        int[][] testCases = {
                {1, 5, 3, 9, 7},
                {10, 10, 10},
                {5},
                {10, 8},
                {-1, -5, -2},
                {}
        };
        for (int[] t : testCases) {
            int result = sol.secondLargest(t);
            System.out.println("Ket qua: " + result);
        }
    }
}
    

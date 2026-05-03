import java.util.concurrent.Callable;

public class SecondLargestTask implements Callable<Integer> {
    private final int[] array;
    private final int index;

    public SecondLargestTask(int[] array, int index) {
        this.array = array;
        this.index = index;
    }

    @Override
    public Integer call() {
        // Cần ít nhất 2 phần tử khác nhau để có số lớn thứ hai
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : array) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num < first) {
                second = num;
            }
        }

        // Trả về null nếu không tìm được số lớn thứ hai hợp lệ
        if (second == Integer.MIN_VALUE) {
            return null;
        }
        return second;
    }
}

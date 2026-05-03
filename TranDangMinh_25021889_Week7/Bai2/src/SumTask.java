import java.util.concurrent.Callable;
public class SumTask implements Callable<Integer> {
    private final int[] array;
    private final int start;
    private final int end;
    public SumTask(int[] array, int start, int end){
        this.array = array;
        this.start = start;
        this.end = end;
    }
    public Integer call(){
        int sum = 0;
        for (int i = start; i < end; i ++){
            sum += array[i];
        }
        System.out.println(Thread.currentThread().getName()
                + " tính tổng từ index " + start + " đến " + (end - 1) + " = " + sum);
        return sum;
    }
}

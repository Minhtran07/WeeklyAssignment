import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
interface Sorter{
    int[] sort(int[] arr);
}
class LegacySorter{
    public int[] quicksort(int[] arr){
        int[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);
        return sortedArr;
    }
}
class SorterAdapter implements Sorter{
    private LegacySorter legacySorter;
    public SorterAdapter(LegacySorter legacySorter){
        this.legacySorter = legacySorter;
    }

    @Override
    public int[] sort(int[] arr) {
        return legacySorter.quicksort(arr);
    }
}
class ReportTemplate implements Cloneable{
    private String title;
    private String footer;
    private List<String> sections;
    public ReportTemplate(String title, String footer, List<String> sections){
        this.title = title;
        this.footer = footer;
        this.sections = new ArrayList<>(sections);
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public ReportTemplate clone(){
        try{
        ReportTemplate cloned = (ReportTemplate) super.clone();
        cloned.sections = new ArrayList<>(this.sections);
        return cloned;
        }catch (CloneNotSupportedException e){
            throw new AssertionError("Tính năng Clone không được hỗ trợ", e);
        }
    }
    @Override
    public String toString() {
        return "Report [" +
                "Title: '" + title + '\'' +
                ", Footer: '" + footer + '\'' +
                ", Sections: " + sections +
                ']';
    }
}
public class Main {
    public static void main(String[] args){
        System.out.println("Adapter test");
        int[] numbers = {5,6,3,7,2,8};
        System.out.println("origin arr: " + Arrays.toString(numbers));
        LegacySorter legacySorter = new LegacySorter();
        Sorter sorter = new SorterAdapter(legacySorter);
        int[] sortedNumbers = sorter.sort(numbers);
        System.out.println("arr after: " + Arrays.toString(sortedNumbers));
        System.out.println("prototype test ");
        List<String> initialSections = Arrays.asList("part1", "part2", "part3");
        ReportTemplate rootTemplate = new ReportTemplate("ronaldo", "minhtran", initialSections);

        ReportTemplate clone1 = rootTemplate.clone();
        ReportTemplate clone2 = rootTemplate.clone();

        clone1.setTitle("mbappe");
        clone2.setTitle("lamineyamal");
        System.out.println("base : " + rootTemplate);
        System.out.println("copy1: " + clone1);
        System.out.println("copy2: " + clone2);
    }

}

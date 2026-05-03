import java.util.ArrayList;
class ArrayUtils {
    public static <T> void swap(T[] array, int i, int j){
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    public static <T extends Comparable<T>> void sort(T[] array){
        int n = array.length;
        boolean swapped;
        for (int i = 0;i<n-1;i++){
            swapped = false;
            for (int j = 0; j<n-i-1;j++){
                if (array[j].compareTo(array[j+1])>0){
                    swap(array,j,j+1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
class Student implements Comparable<Student>{
    private String name;
    public Student(String name){
        this.name= name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);
    }
    @Override
    public String toString(){
        return this.name;
    }
}
public class Main {
    public static void main(String[] args) {
        Integer[] intArray = {5,1,3,2};
        ArrayUtils.sort(intArray);
        for (Integer num : intArray){
            System.out.print(num + " ");
        }
        System.out.println();
        String[] strArray = {"Java", "C++", "Python"};
        ArrayUtils.sort(strArray);
        for (String str : strArray) {
            System.out.print(str + " ");
        }
        System.out.println();
        Student[] students = {new Student("B"), new Student("A")};
        ArrayUtils.sort(students);
        for (Student student: students){
            System.out.print(student + " ");
        }
    }
}
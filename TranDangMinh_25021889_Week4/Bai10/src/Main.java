import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
abstract class MediaItem{
    protected String id, name;
    public MediaItem(String id,String name){
        this.id = id;
        this.name = name;
    }
    public abstract void getInfo();
}
class Book extends MediaItem{
    private String author;
    private int pages;
    public Book(String id,String name,String author,int pages){
        super(id, name);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public void getInfo() {
        System.out.println(name + " - " + author + " - " + pages);
    }
}
class DVD extends MediaItem {
    private String director;
    private int duration;

    public DVD(String id, String name, String director, int duration) {
        super(id, name);
        this.director = director;
        this.duration = duration;
    }

    @Override
    public void getInfo() {
        System.out.println(name + " - " + director + " - " + duration);
    }
}
class LibrarySection<T extends MediaItem>{
    private List<T> items;
    public LibrarySection(){
        this.items = new ArrayList<>();

    }
    public void addItem(T item){
        items.add(item);
    }
    public void remove(T item){
        items.remove(item);
    }
    public void displayItems(){
        for (T item: items){
            item.getInfo();
        }
    }
}
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int  n = sc.nextInt();
        sc.nextLine();
        LibrarySection<Book> bookLibrarySection = new LibrarySection<>();
        LibrarySection<DVD> dvdLibrarySection = new LibrarySection<>();
        for (int i = 0; i < n; i ++){
            String[] parts = sc.nextLine().split(" ");
            String type = parts[0];
            String id = parts[1];
            String name = parts[2];
            if (type.equals("B")){
                String author = parts[3];
                int pages = Integer.parseInt(parts[4]);
                bookLibrarySection.addItem(new Book(id, name,author,pages));
            } else if (type.equals("D")) {
                String director = parts[3];
                int duration = Integer.parseInt(parts[4]);
                dvdLibrarySection.addItem(new DVD(id,name,director,duration));
            }
        }
        System.out.println("Khu vực Sách:");
        bookLibrarySection.displayItems();
        System.out.println("Khu vực DVD:");
        dvdLibrarySection.displayItems();
        sc.close();
    }
}

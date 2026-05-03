import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
class Book{
    private String id,title,author;
    private int year;
    public Book(String id, String title, String author, int year){
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
    @Override
    public String toString(){
        return ("id: " + id + " title: " + title + " author: " + author + " year: " + year);
    }
}
class ArrayListLibrary{
    private List<Book> books = new ArrayList<>();
    public void addBook(Book book){
        books.add(book);
    }
    public Book findBookById(String id){
        for (Book book : books ){
            if (book.getId().equals(id)){
                return book;
            }
        }
        return null;
    }
    public void deleteBookById(String id){
        books.removeIf(book -> book.getId().equals(id));
    }
    public void printAllBooks(){
        if (books.isEmpty()){
            System.out.println("Thu vien het sach");
            return;
        }
        for (Book book : books){
            System.out.println(book);
        }
    }
}
class HashMapLibrary{
    private Map<String, Book> books = new HashMap<>();
    public void addBook(Book book){
        books.put(book.getId(), book);
    }
    public Book findBookById(String id){
        return books.get(id);
    }
    public void deleteBookById(String id){
        books.remove(id);
    }
    public void printAllBooks(){
        if (books.isEmpty()){
            System.out.println("Thu vien het sach");
            return;
        }
        for (Book book : books.values()){
            System.out.println(book);
        }
    }
}
class TreeMapLibrary{
    private Map<String, Book> books = new TreeMap<>();
    public void addBook(Book book){
        books.put(book.getId(), book);
    }
    public Book findBookById(String id){
        return books.get(id);
    }
    public void deleteBookById(String id){
        books.remove(id);
    }
    public void printAllBooks(){
        if (books.isEmpty()){
            System.out.println("thu vien het sach");
            return;
        }
        for(Book book: books.values()){
            System.out.println(book);
        }
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        // tao data test
        Book b1 = new Book("B01", "Tokuda", "TrieuNguyen", 2001);
        Book b2 = new Book("B02", "Eimi", "PhucXo", 2002);
        Book b3 = new Book("B03", "Fukada", "TuanNghia", 2003);
        Book b4 = new Book("B04", "Mia", "DangMinh", 2004);
        Book b5 = new Book("B05", "Kalifa", "CS3", 2005);

        System.out.println("--- Test ArrayList ---");
        ArrayListLibrary list = new ArrayListLibrary();
        list.addBook(b1);
        list.addBook(b2);
        list.addBook(b3);
        list.addBook(b4);
        list.addBook(b5);
        System.out.println("Tim sach B02: " + list.findBookById("B02"));
        list.deleteBookById("B01");
        System.out.println("List sau khi xoa B01:");
        list.printAllBooks();

        System.out.println();

        System.out.println("--- Test HashMap ---");
        HashMapLibrary map = new HashMapLibrary();
        map.addBook(b1);
        map.addBook(b2);
        map.addBook(b3);
        map.addBook(b4);
        map.addBook(b5);

        System.out.println("Tim sach B05: " + map.findBookById("B05"));
        map.deleteBookById("B04");
        System.out.println("Map sau khi xoa B04 (thu tu in ra lung tung la binh thuong nha):");
        map.printAllBooks();

        System.out.println();

        System.out.println("--- Test TreeMap ---");
        TreeMapLibrary tree = new TreeMapLibrary();
        tree.addBook(b1);
        tree.addBook(b2);
        tree.addBook(b3);
        tree.addBook(b4);
        tree.addBook(b5);

        System.out.println("Tim sach B03: " + tree.findBookById("B03"));
        tree.deleteBookById("B05");
        System.out.println("Tree sau khi xoa B05 (da duoc sort lai):");
        tree.printAllBooks();
    }
}

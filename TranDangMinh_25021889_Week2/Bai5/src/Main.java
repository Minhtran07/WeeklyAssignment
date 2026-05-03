class Book{
    private String title;
    private String author;
    private double price;
    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    @Override
    public boolean equals(Object obj){
        Book other = (Book) obj;
        return (this.price == other.price && this.author.equals(other.author) && this.title.equals(other.title));
    }
}
public class Main {
    public static void main(String[] args){
        Book b1 = new Book("Vua", "MinhTran", 999);
        Book b2 = new Book("Vua", "MinhTran", 999);
        System.out.println("So sanh b1 va b2 "+(b1==b2));
        System.out.println("So sanh b1 va b2 "+ b1.equals(b2));
    }
}


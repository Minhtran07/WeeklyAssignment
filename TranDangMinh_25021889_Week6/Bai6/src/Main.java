import java.util.ArrayList;
import java.util.List;

// Abstract class định nghĩa thành phần cơ bản của hệ thống file
abstract class FileSystemItem {
    protected String name;
    protected Folder parent;

    public FileSystemItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Thiết lập thư mục cha để có thể truy ngược lại đường dẫn tuyệt đối
    public void setParent(Folder parent) {
        this.parent = parent;
    }

    // Hàm đệ quy để lấy đường dẫn (targetPath)
    public String getPath() {
        if (parent == null) {
            return "/" + name;
        }
        return parent.getPath() + "/" + name;
    }

    // Phương thức trừu tượng yêu cầu các lớp con phải triển khai
    public abstract void print(String indent);
}

// Lớp đại diện cho File
class FileItem extends FileSystemItem {
    private int size; // Kích thước file (KB)

    public FileItem(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + "KB)");
    }
}

// Lớp đại diện cho Folder
class Folder extends FileSystemItem {
    private List<FileSystemItem> children;

    public Folder(String name) {
        super(name);
        this.children = new ArrayList<>();
    }

    // Thêm phần tử con và thiết lập cha cho phần tử đó
    public void addItem(FileSystemItem item) {
        children.add(item);
        item.setParent(this);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Folder: " + name);
        // In các phần tử con với indent (khoảng trắng) tăng thêm
        for (FileSystemItem child : children) {
            child.print(indent + "  ");
        }
    }
}

// Lớp đại diện cho Shortcut
class Shortcut extends FileSystemItem {
    private FileSystemItem target;

    public Shortcut(String name, FileSystemItem target) {
        super(name);
        this.target = target;
    }

    @Override
    public void print(String indent) {
        // Lấy đường dẫn động của target
        System.out.println(indent + "Shortcut: " + name + " -> " + target.getPath());
    }
}

// Lớp Main chạy chương trình
public class Main {
    public static void main(String[] args) {
        // Tạo thư mục gốc (Level 0)
        Folder root = new Folder("root");

        // Tạo thư mục con (Level 1)
        Folder docs = new Folder("docs");
        root.addItem(docs);

        // Tạo các file bên trong thư mục docs (Level 2)
        FileItem fileA = new FileItem("a.txt", 12);
        FileItem fileB = new FileItem("b.txt", 8);
        docs.addItem(fileA);
        docs.addItem(fileB);

        // Tạo Shortcut trỏ tới fileA đặt trong docs
        Shortcut aShortcut = new Shortcut("a-shortcut", fileA);
        docs.addItem(aShortcut);

        // Tạo file đặt trực tiếp ở root (Level 1)
        FileItem readme = new FileItem("readme.md", 4);
        root.addItem(readme);

        // Gọi hàm in từ node gốc
        root.print("");
    }
}
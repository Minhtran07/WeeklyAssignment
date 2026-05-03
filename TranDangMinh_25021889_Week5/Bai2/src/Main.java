import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
class Customer{
    private String id;
    private String name;
    public Customer(String id, String name){
         this.id = id;
         this.name = name;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString(){
        return "Khách hàng [" + id + " - " + name + "]";
    }
}
class Message{
    private String id, content;
    public Message(String id, String content){
        this.id = id;
        this.content = content;
    }

    public String getContent() {
        return content;
    }
    @Override
    public String toString(){
        return content;
    }
}
class Ticket {
    private String id;
    private String content;
    private long timestamp;

    public Ticket(String id, String content, long timestamp) {
        this.id = id;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getContent() {
        return content;
    }
}
public class Main {
    private Queue<Customer> customerQueue;
    private Stack<Message> messageStack;
    public Main(){
        this.customerQueue = new LinkedList<>();
        this.messageStack = new Stack<>();
    }
    public void addCustomer(Customer customer){
        customerQueue.add(customer);
        System.out.println("đã thêm " + customer.getName());
    }
    public Customer processNextCustomer(){
        if (customerQueue.isEmpty()){
            System.out.println("hàng đợi không còn khách hàng");
            return null;
        }
        Customer currentCustomer = customerQueue.poll();
        System.out.println("đang làm việc với khách hàng " + currentCustomer.getName());
        messageStack.clear();
        return currentCustomer;
    }
    public void typeMessage(Message msg){
        messageStack.push(msg);
        System.out.println("nhân viên gõ " + msg.getContent());
    }
    public void viewLastMessage(){
        if(messageStack.isEmpty()){
            System.out.println("lịch sử trống");
        }
        else{
            System.out.println("xem lại câu vừa gõ " + messageStack.peek().getContent());
        }
    }
    public void undoLastMessage() {
        if (messageStack.isEmpty()) {
            System.out.println("không có tin nhắn nào để Undo.");
        } else {
            Message removedMsg = messageStack.pop();
            System.out.println("đã Undo tin nhắn: " + removedMsg.getContent());
        }
    }
    public static void main(String[] args){
        Main system = new Main();
        Customer customerA = new Customer("C001", "Khách hàng A");
        Customer customerB = new Customer("C002", "Khách hàng B");
        system.addCustomer(customerA);
        system.addCustomer(customerB);
        system.processNextCustomer();
        system.typeMessage(new Message("M01", "hello"));
        system.typeMessage(new Message("M02", "hihihihi"));
        system.typeMessage(new Message("M03", "cccc."));
        system.viewLastMessage();
        system.undoLastMessage();
        system.typeMessage(new Message("M04", "sorrybaby"));
        system.processNextCustomer();
        system.typeMessage(new Message("M05", "hohohoho"));
        System.out.println("Bấm xử lý tiếp theo...");
        system.processNextCustomer();
    }
}

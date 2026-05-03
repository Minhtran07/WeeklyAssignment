class Animal{
    public void makeSound(){
        System.out.println("Animal sound");
    }
}
class Dog extends Animal{
    @Override
    public void makeSound() {
        System.out.println("Woof Woof");
    }
}
class Cat extends Animal{
    @Override
    public void makeSound() {
        System.out.println("Meows Meows");;
    }
}
class Duck extends Animal{

}

public class Main {
    public static void main(String[] args) {
//        Animal a = new Dog();
//        Cat c = (Cat) a;
//        c.makeSound();
// javac khong co loi vi a la animal va cat la 1 loai animal
// java co loi: loi java.lang.ClassCastException: : class Dog cannot be cast to class Cat
        System.out.println("Trước khi sửa:");
        System.out.println("java.lang.ClassCastException: : class Dog cannot be cast to class Cat");
        Animal a = new Dog();
        if (a instanceof Cat){
            Cat c = (Cat) a;
            c.makeSound();
        }
        else{
            System.out.println("Sau khi sửa:");
            System.out.println("Đây không phải là Mèo!");
        }
    }

}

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
    public static void main(String[] args){
        Animal[] zoo = new Animal[4];
        zoo[0] = new Dog();
        zoo[1] = new Cat();
        zoo[2] = new Duck();
        zoo[3] = new Dog();
        for (int i = 0; i < zoo.length; i++){
            zoo[i].makeSound();
        }
    }
}

// Vit keo Animal sound, tai vi lop Duck ke thua tu lop Animal nhung lop Duck khong override nen tu dong tim nguoc len Animal

package Inheritance;

public class Test {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);
        dog.sound();
        cat.sound();
        dog.eat();
        cat.eat();
    }
}

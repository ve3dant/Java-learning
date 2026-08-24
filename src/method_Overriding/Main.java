package method_Overriding;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        Dog dog = new Dog();
        Fish fish = new Fish();
        Car car1 = new Car("Ford", "Mustang", "Yellow", 2026);
        Car car2 = new Car("Maruti", "Swift", "White", 2026);
        Car car3 = new Car("Maruti", "800", "Grey", 2026);
        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);
    }
}

package Inheritance;

public class Main {
    static void main(String[] args) {
        Car car1 =new Car("Tesla", "Space","CyberTruck", 2025);
        Car car2 =new Car("Maruti", "Red","Swift", 2024);
        car1.print();
        car2.print();
        car1.start();
        car2.stop();
    }
}

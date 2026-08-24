package Composition;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Swift","Red","V8");
        System.out.println(car.color);
        System.out.println(car.model);
        System.out.println(car.engine.engineType);

    }
}


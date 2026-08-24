package Composition;

public class Car {
    String model;
    String color;
    Engine engine;
    Car(String model, String color, String engineType) {
        this.model = model;
        this.color = color;
        this.engine = new Engine(engineType) ;
    }
    void startCar() {
        System.out.println("Starting Car ...");
        engine.startEngine();
    }
}

package Composition;

public class Engine {
    String engineType;
    public Engine(String engineType) {
        this.engineType = engineType;
    }
    void startEngine() {
        System.out.println("Engine Roaring...");
    }
}

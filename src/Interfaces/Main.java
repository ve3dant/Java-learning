package Interfaces;

public class Main {
    public static void main(String[] args) {
        Hawk hawk = new Hawk();
        Fish fish = new Fish();
        Rabbit rabbit = new Rabbit();
        rabbit.run();
        fish.run();
        fish.hunt();
        hawk.hunt();

    }
}

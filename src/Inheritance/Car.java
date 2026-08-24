package Inheritance;
public class Car {
    String model;
    String brand;
    String color;
    int year;
    Car(String brand, String color, String model, int year) {
        this.brand = brand;
        this.color = color;
        this.model = model;
        this.year = year;
    }
    void print(){
        System.out.println(this.brand + " " + this.color + " " + this.model + " " + this.year);
    }
    void start() {
        System.out.println(this.model +" Starting Car");
    }
    void stop() {
    System.out.println(this.model + " Stopping Car");}
}

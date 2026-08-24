package Abstraction;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(3,4);
        Triangle triangle = new Triangle(1,2);
        circle.display();
        System.out.println(circle.area());
        triangle.display();
        System.out.println(triangle.area());
        rectangle.display();
        System.out.println(rectangle.area());
    }
}

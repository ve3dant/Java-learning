package Schoool;

public class Staff extends Person {
    final private int id;
    private double salary;
    public Staff(int id,String name, int age, String gender, double salary) {
        super(name,age,gender);
        this.salary = salary;
        this.id = id;

    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
}

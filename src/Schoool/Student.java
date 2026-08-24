package Schoool;

public class Student extends Person {
    final private int id;
    private double gpa;
    Student(int id, String name, int age, String gender, double gpa) {
        super(name,age,gender );
        this.gpa = gpa;
        this.id = id;
    }

    public double getResult() {
        return gpa;
    }
    public double setGpa(double newgpa) {
        if(newgpa<0){
            return gpa;
        }
        else{
            gpa = newgpa;
        }
        return newgpa;
    }
}

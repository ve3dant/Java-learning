package Schoool;

import java.util.Scanner;

public class ERP {
    public static void main(String[] args) {
        Person person;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Role:(1.Student /2.Staff): ");
        int role = scanner.nextInt();
        if(role == 1) {

            System.out.println("Enter Student ID: ");
            int id = scanner.nextInt();
            System.out.println("Enter Student Name: ");
            String name = scanner.next();
            System.out.println("Enter Student Age: ");
            int age = scanner.nextInt();
            System.out.println("Enter Student Gender: ");
            String gender = scanner.next();
            System.out.println("Enter Student GPA: ");
            double gpa = scanner.nextDouble();
            person = new Student(id, name, age, gender, gpa);
            Student student = (Student) person;
            System.out.println(student.getInfo());
            System.out.println(student.getResult());
            System.out.println(student.setGpa(-1));
            System.out.println(student.getInfo());
        }
        else if(role == 2){
            System.out.println("Enter Staff ID: ");
            int id = scanner.nextInt();
            System.out.println("Enter Staff Name: ");
            String name = scanner.next();
            System.out.println("Enter Staff Age: ");
            int age = scanner.nextInt();
            System.out.println("Enter Staff Gender: ");
            String gender = scanner.next();
            System.out.println("Enter Staff SALARY: ");
            double salary = scanner.nextDouble();
            person = new Staff(id,name,age,gender,salary)  ;
            System.out.println(person.getInfo());

        }
        else {
            System.out.println("Invalid Input");
        }

    }
}

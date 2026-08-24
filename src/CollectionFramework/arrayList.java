package CollectionFramework;

import Composition.Car;
import Composition.Engine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class arrayList {
    public static void main(String[] args) {

        ArrayList<String> carsName = new ArrayList<>();
        ArrayList<String> carsColor = new ArrayList<>();
        ArrayList<String> carsType = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of cars:  ");
        int num = scanner.nextInt();
        for(int i=0;i<num;i++){
            System.out.print("Enter car's name: ");
            String name = scanner.next();
            System.out.print("Enter car's color: ");
            String color = scanner.next();
            System.out.print("Enter car's Type: ");
            String engineType = scanner.next();
            carsName.add(name);
            carsColor.add(color);
            carsType.add(engineType);
        }
        Collections.sort(carsName);
        Collections.sort(carsColor);
        Collections.sort(carsType);
        System.out.println(carsName);
        System.out.println(carsColor);
        System.out.println(carsType);

+    }
}

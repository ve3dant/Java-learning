package practiceTryandHit;

import java.util.Scanner;

public class NameSeparator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = scanner.nextLine();
        String firstName = firstName(name);
        System.out.println(firstName);
    }
    static String firstName(String name){
        for(int i = 0; i < name.length(); i++){
            if(name.charAt(i)==' '){
                return name.substring(0, i);
            }
        }
    return name;}
}

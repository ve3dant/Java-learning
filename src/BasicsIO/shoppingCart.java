package BasicsIO;

import java.util.Scanner;

public class shoppingCart {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] food = new String[10];
        boolean flag = true;
        int i =0;
        while(flag){
            System.out.print("Enter Food item(Q to quit): ");
            food[i]  = scanner.nextLine();
            if(food[i].equalsIgnoreCase("q")){
                flag = false;
            }
            else {
            i++;}
        }
        for(int j=0;j<i;j++){
            System.out.println(j+1+"."+food[j]);
        }
    }
}

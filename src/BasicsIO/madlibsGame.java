package BasicsIO;

import java.util.Scanner;

public class madlibsGame {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String noun1  = scanner.nextLine();
        String noun2  = scanner.nextLine();
        String adjective1  = scanner.nextLine();
        int num = scanner.nextInt();
        System.out.printf("I saw a stream of %s\n", noun1);
        System.out.printf("Streamer was %s\n", adjective1);
        System.out.printf("He has %d FIR on him.\n", num);
        System.out.printf("Streamer used to do %s\n", noun2);
    }
}

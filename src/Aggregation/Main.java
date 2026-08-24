package Aggregation;

import java.util.*;
import java.io.*;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Book book1 = new Book("Chemistry" , 234);
        Book book2 = new Book("Physics" , 321);
        Book book3 = new Book("Mathematics" , 512);
        Book[] books = {book1, book2, book3};
        Library library = new Library("West Zone Library", 1987, books);
        library.getLibraryInfo();
    }
}

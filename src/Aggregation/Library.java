package Aggregation;

import java.util.Arrays;

public class Library {
    String Name;
    int yearOfEast;
    Book[] books;
    Library(String name, int yearOfEast,  Book[] books) {
        Name = name;
        this.yearOfEast = yearOfEast;
        this.books = books;
    }
    void getLibraryInfo() {
        System.out.println(this.Name + ", " + this.yearOfEast);
        for(Book book : this.books){
            System.out.println(book);
        }
    }
}

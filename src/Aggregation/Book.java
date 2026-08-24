package Aggregation;

public class Book {
    String bookName;
    int noOfPages;
    Book(String bookName, int noOfPages) {
        this.bookName = bookName;
        this.noOfPages = noOfPages;
    }
    String getBookInfo() {
        return bookName + noOfPages;
    }
    @Override
    public String toString() {
        return "{name='" + bookName + "', pages=" + noOfPages + "}";
    }
}

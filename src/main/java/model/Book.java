package model;

public class Book extends LibraryItem{

    public Book(int id, String title, String author, String genre, int year) {
        super(id, title, author, genre, year);
    }


    @Override
    public String getType() {
        return "Book";
    }
}

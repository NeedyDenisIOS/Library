package domain.service;

import domain.model.LibraryItem;

import java.util.List;

public interface BookService {

    void addBook(LibraryItem book);
    void removeBook(long id);
    LibraryItem findBook(long id);
    List<LibraryItem> getAllBooks();
}

package domain.repository;

import domain.model.LibraryItem;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface BookRepository {

    void save(LibraryItem book);
    void delete(long id);
    LibraryItem findById(long id);
    List<LibraryItem> findAll();

}
